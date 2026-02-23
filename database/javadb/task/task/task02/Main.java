package task.task02;

import helper.util.Color;
import helper.util.JDBCHelper;
import oracle.jdbc.OracleTypes;
import task.Util;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class User {
  String id;
  String password;
  String name;
  int age;
  String gender;
  String email;

  public User(final String id, final String password, final String name, final int age, final String gender, final String email) {
    this.id = id;
    this.password = password;
    this.name = name;
    this.age = age;
    this.gender = gender;
    this.email = email;
  }

  @Override
  public String toString() { return "사용자 정보: [아이디=%s][비밀번호=%s][이름=%s][나이=%d][성별=%s][이메일=%s]".formatted(id, password, name, age, gender, email); }
}

public class Main {
  @SuppressWarnings("CallToPrintStackTrace")
  public static void main(String[] args) {
    System.out.println("[로그인 화면]");

    try (var conn = JDBCHelper.GetOracleConnection("javalink", "javalink")) {
      if (conn == null) {
        System.err.println(Color.red + "[연결 실패]" + Color.reset);
        return;
      }

      boolean keep = true;

      while (keep) {
        System.out.println("[아이디와 비밀번호를 입력하세요]");
        System.out.print("ID: ");
        String id = Util.getStr();

        if (id.equals("q")) {
          System.out.println("[로그인 중단]");
          break;
        }

        System.out.print("PW: ");
        String pw = Util.getStr();

        boolean usePS = false;
        User u = null;
        String s;

        // Statement: 위험해서 쓰지 않음 (SQL Injection)
        /*
        Statement st = conn.createStatement();
        var r = st.executeQuery("SELECT * FROM Member WHERE id='" + id + "' AND password='" + pw + "'");
        if (r.next())
          u = new User(r.getString("id"), r.getString("password"), r.getString("name"), r.getInt("age"), r.getString("gender"),
                       r.getString("email"));
        s = "Statement";
        */

        // noinspection ConstantValue
        if (usePS) {
          // PreparedStatement: 클라이언트에서 안전하게 Statement 준비 및 조합 (SQL Injection 방어)
          PreparedStatement ps = conn.prepareStatement("SELECT * FROM MEMBER WHERE id=? AND password=?");
          ps.setString(1, id);
          ps.setString(2, pw);
          var rs = ps.executeQuery();
          if (rs.next())
            u = new User(rs.getString("ID"), rs.getString("PASSWORD"), rs.getString("NAME"), rs.getInt("AGE"), rs.getString("GENDER"),
                         rs.getString("EMAIL"));
          s = "PreparedStatement";
        } else {
          // CallableStatement: 서버에서 미리 정의된 PROCEDURE 사용
          CallableStatement cs = conn.prepareCall("{ call P_LOGIN(?, ?, ?) }");
          cs.setString(1, id);
          cs.setString(2, pw);
          cs.registerOutParameter(3, OracleTypes.CURSOR);
          cs.execute();

          try (var rsp = (ResultSet) cs.getObject(3)) {
            if (rsp.next())
              u = new User(rsp.getString("ID"), rsp.getString("PASSWORD"), rsp.getString("NAME"), rsp.getInt("AGE"), rsp.getString("GENDER"),
                           rsp.getString("EMAIL"));
            cs.close();
          }
          s = "CallableStatement";
        }

        if (u != null) {
          System.out.println(Color.green + "[로그인 성공 - " + s + "]" + Color.reset);
          System.out.println(u);
          keep = false;
        } else {
          System.out.println(Color.red + "[로그인 실패]" + Color.reset);
        }
      }
    } catch (SQLException e) { e.printStackTrace(); } finally { System.out.println("[프로그램 종료]"); }
  }
}
