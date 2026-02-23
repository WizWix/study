package study.bbs.dao;

import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import study.bbs.dto.ContentDto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContentDao implements IDao {
  JdbcTemplate template;

  public ContentDao(JdbcTemplate template) {
    this.template = template;
  }

  @Override
  public void deleteDao(String strId) {
    String query = "DELETE FROM javalink.mybatis_bbs WHERE mId = ?";
    this.template.update(query, ps -> ps.setInt(1, Integer.parseInt(strId)));
  }

  @Override
  public ArrayList<ContentDto> listDao() {
    String query = "SELECT * FROM javalink.mybatis_bbs";
    List<ContentDto> dtos = this.template.query(query, new BeanPropertyRowMapper<>(ContentDto.class));
    return new ArrayList<>(dtos);
  }

  @Override
  public ContentDto viewDao(String strId) {
    String query = "select * from javalink.MYBATIS_BBS where mId=?";
    return this.template.queryForObject(query, new BeanPropertyRowMapper<>(ContentDto.class));
  }

  @Override
  public void writeDao(String mWriter, String mContent) {
    String query = "insert into javalink.mybatis_bbs (mId, mWriter, mContent) values (mybatis_bbs_seq.nextval, ?, ?)";
    this.template.update(new PreparedStatementCreator() {
      @Override
      public @NonNull PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, mWriter);
        ps.setString(2, mContent);
        return ps;
      }
    });
  }

  @Autowired
  public void setTemplate(JdbcTemplate template) {
    this.template = template;
  }
}
