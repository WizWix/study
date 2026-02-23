package task.task13.q1;

import helper.util.JDBCHelper;

import java.sql.SQLException;
import java.sql.Types;

public class Main {
  public static void main(String[] args) {
    String p1v = "a";
    String p2v = "b";

    // String sql = "{ call JAVATEST(?, ?, ?) }";
    String sql = "BEGIN JAVATEST(?, ?, ?); END;";

    try (var con = JDBCHelper.GetOracleConnection("javalink", "javalink"); var cs = con.prepareCall(sql)) {
      cs.setString(1, p1v);
      cs.setString(2, p2v);
      cs.registerOutParameter(2, Types.VARCHAR);
      cs.registerOutParameter(3, Types.VARCHAR);

      cs.execute();

      String p2r = cs.getString(2);
      String p3r = cs.getString(3);

      System.out.println("p2: " + p2r);
      System.out.println("p3: " + p3r);
    } catch (SQLException ignored) {}
  }
}
