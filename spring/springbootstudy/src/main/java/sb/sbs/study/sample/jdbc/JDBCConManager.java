package sb.sbs.study.sample.jdbc;

import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@Component
class JDBCConManager {
  private final DataSource ds;

  public JDBCConManager(DataSource ds) {
    this.ds = ds;
  }

  public void printBoards() throws Exception {
    String sql = "select seq, writer, title, content from springboot.sc02_board";
    executeAndPrint(sql, "seq", "writer", "title", "content");
  }

  private void executeAndPrint(String query, String... columns) throws Exception {
    try (Connection con = ds.getConnection()) {
      Statement s = con.createStatement();
      ResultSet r = s.executeQuery(query);
      while (r.next()) {
        StringBuilder row = new StringBuilder();
        for (String col : columns) row.append(r.getString(col)).append(" | ");
        System.out.println(row.substring(0, row.length() - 3));
      }
    }
  }

  public void printUsers() throws Exception {
    String sql = "select id, name, role from springboot.sc02_users";
    executeAndPrint(sql, "id", "name", "role");
  }
}
