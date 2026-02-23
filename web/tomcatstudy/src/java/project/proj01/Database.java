package project.proj01;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.ArrayList;

public class Database {
  DataSource ds;

  public Database() {
    try {
      Context initCtx = new InitialContext();
      ds = (DataSource) initCtx.lookup("java:comp/env/JDBC/Oracle");
    } catch (NamingException e) {
      System.err.println(e.getMessage());
    }
  }

  public ArrayList<Employee> select() {
    var list = new ArrayList<Employee>();
    if (ds == null) {
      System.err.println("DataSource is null");
      return list;
    }
    String sql = "SELECT * FROM JAVALINK.EMP";
    try (
      var c = ds.getConnection();
      var ps = c.prepareStatement(sql);
      var rs = ps.executeQuery()
    ) {
      while (rs.next()) {
        list.add(new Employee(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getInt(4)));
      }
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return list;
  }
}
