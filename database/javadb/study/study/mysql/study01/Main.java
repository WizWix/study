package study.mysql.study01;

import helper.util.JDBCHelper;

import java.sql.SQLException;

class Book {
  public String id;
  public String name;
  public int price;

  public Book(final String id, final String name, final int price) {
    this.id = id;
    this.name = name;
    this.price = price;
  }

  @Override
  public String toString() { return "[ID=%s][NAME=%s][PRICE=%d]".formatted(id, name, price); }
}

public class Main {
  public static void main(String[] args) {
    try (var con = JDBCHelper.GetMySQLConnect("root", "mysql")) {
      var ps = con.prepareStatement("SELECT * FROM madang.book");
      var rs = ps.executeQuery();
      while (rs.next()) {
        Book b = new Book(rs.getString(1), rs.getString(2), rs.getInt(3));
        System.out.println(b);
      }
    } catch (SQLException e) { System.err.println(e.getMessage()); }
  }
}
