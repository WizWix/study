package task.task11;

import helper.util.JDBCHelper;

import java.io.IOException;
import java.io.StringReader;
import java.sql.Clob;
import java.sql.SQLException;

public class Main {
  @SuppressWarnings("ConstantValue")
  public static void main(String[] args) {
    boolean insert = false;

    try (var conn = JDBCHelper.GetOracleConnection("javalink", "javalink")) {
      if (insert) {
        var psw1 = conn.prepareStatement("INSERT INTO JAVALINK.T_NCLOB VALUES(?, ?)");
        StringBuilder sb = new StringBuilder();
        for (int i = 0 ; i < 10000 ; i++) sb.append(i + 1).append(" ");
        String str1 = sb.toString();
        try (var r = new StringReader(str1)) {
          psw1.setInt(1, 1);
          psw1.setClob(2, r);
          psw1.executeUpdate();
        }
        String hgd = "홍길동".repeat(10000);
        try (var r = new StringReader(hgd)) {
          psw1.setInt(1, 2);
          psw1.setClob(2, r);
          psw1.executeUpdate();
        }
        System.out.println("[INSERT success]");
      }
      var psr = conn.prepareStatement("SELECT * FROM JAVALINK.T_NCLOB");
      psr.setFetchSize(1);
      var rs = psr.executeQuery();
      while (rs.next()) {
        int idx = rs.getInt(1);
        Clob c = rs.getClob(2);
        try (var r = c.getCharacterStream()) {
          char[] buf = new char[4096];
          int charsRead;
          System.out.print(idx + ": ");
          while ((charsRead = r.read(buf)) != -1) System.out.print(new String(buf, 0, charsRead));
        }
        System.out.println();
      }
    } catch (SQLException | IOException e) {
      System.err.println("[INSERT failed]");
      System.err.println(e.getMessage());
    }
  }
}
