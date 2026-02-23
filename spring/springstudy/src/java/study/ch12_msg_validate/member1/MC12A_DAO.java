package study.ch12_msg_validate.member1;

import org.jspecify.annotations.NonNull;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class MC12A_DAO {
  private final JdbcTemplate jdbcTemplate;

  public MC12A_DAO(DataSource t) {
    this.jdbcTemplate = new JdbcTemplate(t);
  }

  public int count() {
    Integer r = jdbcTemplate.queryForObject("select count(*) from `madang`.`member`", int.class);
    return Optional.ofNullable(r).orElse(0);
  }

  public void insert(MemberC12A member) {
    KeyHolder kh = new GeneratedKeyHolder();
    int r = jdbcTemplate.update((Connection con) -> {
      var p = con.prepareStatement("insert into `madang`.`member` (email, password, name, regdate) values (?, ?, ?, ?)", new String[] {"id"});
      p.setString(1, member.getEmail());
      p.setString(2, member.getPassword());
      p.setString(3, member.getName());
      p.setTimestamp(4, Timestamp.valueOf(member.getRegisterDateTime()));
      return p;
    }, kh);
    if (kh.getKey() != null) member.setId(kh.getKey().longValue());
  }

  public List<MemberC12A> selectAll() {
    return jdbcTemplate.query("select * from `madang`.`member`", new MC12A_RowMapper());
  }

  public MemberC12A selectByEmail(String email) {
    try {
      return jdbcTemplate.queryForObject("select * from `madang`.`member` where email=?", new MC12A_RowMapper(), email);
    } catch (EmptyResultDataAccessException ignored) {
      return null;
    }
  }

  public void update(MemberC12A member) {
    String email = member.getEmail();
    String password = member.getPassword();
    String name = member.getName();
    jdbcTemplate.update("update `madang`.`member` set password=?, name=? where email=?", password, name, email);
  }

  static class MC12A_RowMapper implements RowMapper<MemberC12A> {
    @Override
    public MemberC12A mapRow(@NonNull ResultSet rs, int rowNum) throws SQLException {
      long id = rs.getLong("id");
      String email = rs.getString("email");
      String password = rs.getString("password");
      String name = rs.getString("name");
      LocalDateTime regdate = rs.getTimestamp("regdate").toLocalDateTime();
      return new MemberC12A(id, email, password, name, regdate);
    }
  }
}
