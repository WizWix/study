package task.task13.q2;

import helper.util.JDBCHelper;

import java.sql.SQLException;
import java.sql.Types;

public class Main {
  public static void main(String[] args) {
    int a = 2;
    int b = 3;

    // String sql = "{ CALL COMPUTE_POWER(?, ?, ?) }";
    String sql = "BEGIN COMPUTE_POWER(?, ?, ?); END;";

    try (var con = JDBCHelper.GetOracleConnection("javalink", "javalink"); var cs = con.prepareCall(sql)) {
      cs.setInt(1, a);
      cs.setInt(2, b);
      cs.registerOutParameter(3, Types.VARCHAR);

      cs.execute();

      int c = cs.getInt(3);

      System.out.printf("%d^%d = %s%n", a, b, c);
    } catch (SQLException ignored) {}
  }
}
