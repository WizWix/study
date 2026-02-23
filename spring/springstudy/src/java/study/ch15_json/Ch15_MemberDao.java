package study.ch15_json;

import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Ch15_MemberDao {
  private final JdbcTemplate jdbcTemplate;
  private RowMapper<Ch15_Member> memRowMapper =
      (rs, rowNum) -> {
        Ch15_Member member = new Ch15_Member(rs.getString("email"),
            rs.getString("password"),
            rs.getString("name"),
            rs.getTimestamp("regdate").toLocalDateTime());
        member.setId(rs.getLong("id"));
        return member;
      };

  public Ch15_MemberDao(@Qualifier("mysqlDataSource") DataSource dataSource) {
    this.jdbcTemplate = new JdbcTemplate(dataSource);
  }

  public int count() {
    Integer r = jdbcTemplate.queryForObject("select count(*) from `madang`.`member`", int.class);
    return Optional.ofNullable(r).orElse(0);
  }

  public void insert(Ch15_Member member) {
    KeyHolder keyHolder = new GeneratedKeyHolder();
    jdbcTemplate.update(new PreparedStatementCreator() {
      @Override
      public @NonNull PreparedStatement createPreparedStatement(@NonNull Connection con) throws SQLException {
        // 파라미터로 전달받은 Connection을 이용해서 PreparedStatement 생성
        PreparedStatement pstmt = con.prepareStatement("insert into `madang`.`member` (email, password, name, regdate) values (?, ?, ?, ?)", new String[] {"ID"});
        // 인덱스 파라미터 값 설정
        pstmt.setString(1, member.getEmail());
        pstmt.setString(2, member.getPassword());
        pstmt.setString(3, member.getName());
        pstmt.setTimestamp(4, Timestamp.valueOf(member.getRegisterDateTime()));
        // 생성한 PreparedStatement 객체 리턴
        return pstmt;
      }
    }, keyHolder);
    Number keyValue = keyHolder.getKey();
    member.setId(Objects.requireNonNull(keyValue).longValue());
  }

  public List<Ch15_Member> selectAll() {
    return jdbcTemplate.query("select * from `madang`.`member`", memRowMapper);
  }

  public Ch15_Member selectByEmail(String email) {
    List<Ch15_Member> results = jdbcTemplate.query("select * from `madang`.`member` where email = ?", memRowMapper, email);
    return results.isEmpty() ? null : results.getFirst();
  }

  public List<Ch15_Member> selectByRegdate(LocalDateTime from, LocalDateTime to) {
    return jdbcTemplate.query("select * from `madang`.`member` where regdate between ? and ? order by regdate desc", (ResultSet rs, int rowNum) -> {
      Ch15_Member member = new Ch15_Member(rs.getString("email"), rs.getString("password"), rs.getString("name"), rs.getTimestamp("regdate").toLocalDateTime());
      member.setId(rs.getLong("id"));
      return member;
    }, from, to);
  }

  public Ch15_Member selectById(Long id) {
    List<Ch15_Member> results = jdbcTemplate.query("select * from `madang`.`member` where id = ?", memRowMapper, id);
    return results.isEmpty() ? null : results.getFirst();
  }

  public void update(Ch15_Member member) {
    jdbcTemplate.update("update `madang`.`member` set name = ?, password = ? where email = ?", member.getName(), member.getPassword(), member.getEmail());
  }
}
