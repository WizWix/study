package task.task03;

import helper.util.Color;
import helper.util.JDBCHelper;
import task.Util;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Member2 {
  String id;
  String password;
  String name;
  int age;
  String address;
  String email;

  public Member2(final String id, final String password, final String name, final int age, final String address, final String email) {
    this.id = id;
    this.password = password;
    this.name = name;
    this.age = age;
    this.address = address;
    this.email = email;
  }

  @Override
  public String toString() { return "회원 정보: [아이디=%s][비밀번호=%s][이름=%s][나이=%d][주소=%s][이메일=%s]".formatted(id, password, name, age, address, email); }
}

public class Main {
  @SuppressWarnings("CallToPrintStackTrace")
  public static void main(String[] args) {
    System.out.println("[프로그램 실행]");
    boolean keep = true;
    try (var conn = JDBCHelper.GetOracleConnection("javalink", "javalink")) {
      while (keep) {
        System.out.println("======================================================================");
        System.out.println("1. 로그인 | 2. 회원 가입 | 3. 회원 정보 수정 | 4. 회원 탈퇴 | 5. 프로그램 종료");
        System.out.println("======================================================================");
        System.out.print("선택> ");
        int sel = Util.getInt();
        if (sel == 1) login(conn);
        else if (sel == 2) join(conn);
        else if (sel == 3) edit(conn);
        else if (sel == 4) remove(conn);
        else if (sel == 5) keep = false;
      }
    } catch (SQLException e) { e.printStackTrace(); } finally { System.out.println("[프로그램 종료]"); }
  }

  private static void login(Connection conn) throws SQLException {
    System.out.print("ID: ");
    String id = Util.getStr();
    System.out.print("PW: ");
    String pw = Util.getStr();
    login(conn, id, pw, true);
  }

  private static void login(Connection conn, String id, String pw, boolean shouldPrintLoginMessage) throws SQLException {
    var ps = conn.prepareStatement("SELECT * FROM MEMBER2 WHERE ID=? AND PASSWORD=?");
    ps.setString(1, id);
    ps.setString(2, pw);
    var rs = ps.executeQuery();
    if (rs.next()) {
      String rId = rs.getString("ID");
      String rPw = rs.getString("PASSWORD");
      String rName = rs.getString("NAME");
      int rAge = rs.getInt("AGE");
      String rAddr = rs.getString("ADDR");
      String rEmail = rs.getString("EMAIL");
      Member2 m = new Member2(rId, rPw, rName, rAge, rAddr, rEmail);
      if (shouldPrintLoginMessage) System.out.println(Color.green + "[로그인 성공]" + Color.reset);
      System.out.println(m);
    } else {
      if (shouldPrintLoginMessage) System.out.println(Color.red + "[로그인 실패]" + Color.reset);
    }
  }

  private static void join(Connection conn) throws SQLException {
    System.out.print("새 ID: ");
    String id = Util.getStr();
    System.out.print("새 PW: ");
    String pw = Util.getStr();
    System.out.print("새 이름: ");
    String name = Util.getStr();
    System.out.print("새 나이: ");
    int age = Util.getInt();
    System.out.print("새 주소: ");
    String addr = Util.getStr();
    System.out.print("새 E-mail: ");
    String email = Util.getStr();

    Member2 m = new Member2(id, pw, name, age, addr, email);
    var ps = conn.prepareStatement("INSERT INTO MEMBER2 VALUES(?, ?, ?, ?, ?, ?)");
    ps.setString(1, m.id);
    ps.setString(2, m.password);
    ps.setString(3, m.name);
    ps.setInt(4, m.age);
    ps.setString(5, m.address);
    ps.setString(6, m.email);
    var rs = ps.executeUpdate();
    if (rs == 1) System.out.println(Color.green + "[새 계정 생성 성공]" + Color.reset);
    else System.err.println(Color.red + "[새 계정 생성 실패]" + Color.reset);
  }

  private static void edit(Connection conn) throws SQLException {
    System.out.println("[변경할 계정 정보 입력]");
    System.out.print("ID: ");
    String id = Util.getStr();

    if (id.isEmpty()) {
      System.err.println(Color.red + "[ID가 비었습니다]" + Color.reset);
      return;
    }

    System.out.print("PW: ");
    String pw = Util.getStr();

    var ps = conn.prepareStatement("SELECT ID, PASSWORD FROM MEMBER2 WHERE ID=? AND PASSWORD=?");
    ps.setString(1, id);
    ps.setString(2, pw);
    var rs = ps.executeQuery();
    if (rs.next()) {
      HashMap<Integer, List<String>> u = new HashMap<>();
      int count = 0;

      System.out.print("새 PW: ");
      String npw = Util.getStr();
      if (!npw.isEmpty()) u.put(count++, List.of("PASSWORD=?", npw, "String"));
      System.out.print("새 이름: ");
      String name = Util.getStr();
      if (!name.isEmpty()) u.put(count++, List.of("NAME=?", name, "String"));
      System.out.print("새 나이: ");
      int age = Util.getInt();
      if (age > 0) u.put(count++, List.of("AGE=?", name, "Int"));
      System.out.print("새 주소: ");
      String addr = Util.getStr();
      if (!addr.isEmpty()) u.put(count++, List.of("ADDR=?", name, "String"));
      System.out.print("새 이메일: ");
      String email = Util.getStr();
      if (!email.isEmpty()) u.put(count++, List.of("EMAIL=?", name, "String"));

      if (count > 0) {
        StringBuilder sb = new StringBuilder("UPDATE MEMBER2 SET ");
        ArrayList<List<String>> a = new ArrayList<>();
        for (int i = 0; i < count; i++) {
          var f = u.get(i);
          sb.append(i > 0 ? ", " : "");
          sb.append(f.get(0));
          a.add(List.of(f.get(1), f.get(2)));
        }
        sb.append(" WHERE ID=?");
        a.add(List.of(id, "String"));

        var pps = conn.prepareStatement(sb.toString());
        for (int i = 0; i < a.size(); i++){
          String v = a.get(i).get(0);
          String t = a.get(i).get(1);
          int idx = i + 1;
          if ("Int".equalsIgnoreCase(t)) pps.setInt(idx, Integer.parseInt(v));
          else pps.setString(idx, v);
        }

        int r = pps.executeUpdate();
        if (r > 0) System.out.println(Color.green + "[계정 정보가 성공적으로 변경되었습니다]" + Color.reset);
        else System.out.println(Color.red + "[계정 정보 변경에 실패했습니다]" + Color.reset);
        pps.close();
        login(conn, id, npw, false);
      }
    } else {
      System.out.println(Color.red + "[해당하는 계정이 없습니다]" + Color.reset);
    }
  }

  private static void remove(Connection conn) throws SQLException {
    System.out.print("ID: ");
    String id = Util.getStr();
    System.out.print("PW: ");
    String pw = Util.getStr();

    var ps = conn.prepareStatement("DELETE FROM MEMBER2 WHERE ID=? AND PASSWORD=?");
    ps.setString(1, id);
    ps.setString(2, pw);
    var rs = ps.executeUpdate();
    if (rs == 1) System.out.println(Color.green + "[계정 삭제 성공]" + Color.reset);
    else System.err.println(Color.red + "[계정 삭제 실패]" + Color.reset);
  }
}
