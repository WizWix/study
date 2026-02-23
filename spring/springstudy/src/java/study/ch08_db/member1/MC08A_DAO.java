package study.ch08_db.member1;

import org.jspecify.annotations.NonNull;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import study.ch08_db.member1.exception.MC08A_MemberInsertionFailedException;
import study.ch08_db.member1.exception.MC08A_MemberNotFoundException;
import study.ch08_db.member1.exception.MC08A_MemberUpdateFailedException;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Repository
public class MC08A_DAO {
  private final JdbcTemplate jdbcTemplate;

  public MC08A_DAO(DataSource t) {
    this.jdbcTemplate = new JdbcTemplate(t);
  }

  public int count() {
    Integer r = jdbcTemplate.queryForObject("select count(*) from `madang`.`member`", Integer.class);
    if (r == null) r = 0;
    return r;
  }

  public long insert(MemberC08A member) throws MC08A_MemberInsertionFailedException {
    KeyHolder kh = new GeneratedKeyHolder();
    try {
      int r = jdbcTemplate.update((Connection con) -> {
        var p = con.prepareStatement("insert into `madang`.`member` set email=?, password=?, name=?, regdate=?", new String[] {"id"});
        p.setString(1, member.getEmail());
        p.setString(2, member.getPassword());
        p.setString(3, member.getName());
        p.setTimestamp(4, Timestamp.valueOf(member.getRegisterDateTime()));
        return p;
      }, kh);
      if (r == 0) throw new MC08A_MemberInsertionFailedException("Failed to insert new member '%s': update count was 0.".formatted(member.getEmail()));
      return kh.getKey() != null ? kh.getKey().longValue() : -1;
    } catch (DuplicateKeyException e) {
      throw new MC08A_MemberInsertionFailedException("Failed to insert new member '%s': member already exists.".formatted(member.getEmail()), e);
    }
  }

  public Collection<MemberC08A> selectAll() throws MC08A_MemberNotFoundException {
    List<MemberC08A> l = jdbcTemplate.query("select * from `madang`.`member`", new MC08A_RowMapper());
    if (l.isEmpty()) throw new MC08A_MemberNotFoundException("No members found in Database.");
    return l;
  }

  public MemberC08A selectByEmail(String email) throws MC08A_MemberNotFoundException {
    try {
      return jdbcTemplate.queryForObject("select * from `madang`.`member` where email=?", new MC08A_RowMapper(), email);
    } catch (EmptyResultDataAccessException e) {
      throw new MC08A_MemberNotFoundException("Member with email '%s' not found in Database.".formatted(email), e);
    }
  }

  public void update(MemberC08A member) throws MC08A_MemberUpdateFailedException {
    String email = member.getEmail();
    String password = member.getPassword();
    String name = member.getName();
    LocalDateTime regdate = member.getRegisterDateTime();
    int r = jdbcTemplate.update("update `madang`.`member` set password=?, name=?, regdate=? where email=?", password, name, regdate, email);
    if (r == 0) throw new MC08A_MemberUpdateFailedException("Failed to update member '%s': update count was 0. (member not found?)".formatted(member.getEmail()));
  }

  static class MC08A_RowMapper implements RowMapper<MemberC08A> {
    @Override
    public MemberC08A mapRow(@NonNull ResultSet rs, int rowNum) throws SQLException {
      String email = rs.getString("email");
      String password = rs.getString("password");
      String name = rs.getString("name");
      LocalDateTime regdate = rs.getTimestamp("regdate").toLocalDateTime();
      long id = rs.getLong("id");
      return new MemberC08A(id, email, password, name, regdate);
    }
  }
}
