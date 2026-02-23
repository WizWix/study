package helper.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SuppressWarnings("unused")
public final class JDBCHelper {
  private JDBCHelper() {
  }

  public static Connection GetOracleConnection(String id, String pw) {
    return GetOracleConnection(id, pw, "jdbc:oracle:thin:@localhost:1521:orcl");
  }

  public static Connection GetOracleConnection(String id, String pw, String url) {
    try {
      Class.forName("oracle.jdbc.driver.OracleDriver");
    } catch (ClassNotFoundException e) {
      System.err.println(e.getMessage());
      return null;
    }
    Connection conn = null;
    try {
      conn = DriverManager.getConnection(url, id, pw);
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return conn;
  }

  public static Connection GetMySQLConnect(String id, String pw) {
    return GetMySQLConnection(id, pw, "jdbc:mysql://localhost/madang");
  }

  public static Connection GetMySQLConnection(String id, String pw, String url) {
    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
      System.err.println(e.getMessage());
      return null;
    }
    Connection conn = null;
    try {
      conn = DriverManager.getConnection(url, id, pw);
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return conn;
  }
}
