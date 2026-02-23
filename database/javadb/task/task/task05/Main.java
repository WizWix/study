package task.task05;

import helper.util.JDBCHelper;

import java.sql.SQLException;
import java.util.ArrayList;

class SampleDTO {
  String id;
  String name;
  int price;

  public SampleDTO(final String id, final String name, final int price) {
    this.id = id;
    this.name = name;
    this.price = price;
  }

  @Override
  public String toString() { return "[ID=%s][NAME=%s][PRICE=%d]".formatted(id, name, price); }
}

public class Main {
  private static final ArrayList<SampleDTO> arr = new ArrayList<>();

  @SuppressWarnings("CallToPrintStackTrace")
  public static void main(String[] args) {
    try (var conn = JDBCHelper.GetOracleConnection("javalink", "javalink")) {
      var ps = conn.prepareStatement("SELECT * FROM BOOK2 ORDER BY ID");
      var rs = ps.executeQuery();
      while(rs.next()) {
        String id = rs.getString("ID");
        String name = rs.getString("NAME");
        int price = rs.getInt("PRICE");
        SampleDTO d = new SampleDTO(id, name, price);
        arr.add(d);
      }
    } catch (SQLException e) { e.printStackTrace(); } finally { System.out.println("DB Connection closed"); }
    if (!arr.isEmpty()) arr.forEach(System.out::println);
  }
}
