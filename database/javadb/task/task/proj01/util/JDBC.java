package task.proj01.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class JDBC {
  private JDBC() {}

  public static Connection GetConnection(String id, String pw) { return GetConnection(id, pw, "jdbc:oracle:thin:@localhost:1521:orcl"); }

  public static Connection GetConnection(String id, String pw, String url) {
    try { Class.forName("oracle.jdbc.driver.OracleDriver"); } catch (ClassNotFoundException e) {
      System.err.println(e.getMessage());
      return null;
    }
    Connection conn = null;
    try {
      conn = DriverManager.getConnection(url, id, pw);
    } catch (SQLException e) { System.err.println(e.getMessage()); }
    return conn;
  }
}
