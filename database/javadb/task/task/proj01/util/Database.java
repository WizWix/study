package task.proj01.util;

import task.proj01.MMSMember;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;

public class Database implements AutoCloseable {
  private static final Database singleton = new Database();
  private final Connection conn;

  private Database() {
    Connection conn = JDBC.GetConnection("javalink", "javalink");
    if (conn == null) {
      System.err.println(Color.red + "[오류: JDBC 연결 실패]" + Color.reset);
      System.exit(1);
    }
    this.conn = conn;
  }

  public static synchronized Database getInstance() { return singleton; }

  public void addMember(MMSMember m) {
    try {
      var ps = conn.prepareStatement("INSERT INTO JAVALINK.MMS_MEMBER VALUES (MMS_MEMBER_ID_SEQ.NEXTVAL, ?, ?, ?, ?, ?)");
      ps.setString(1, m.name);
      ps.setString(2, m.addr);
      ps.setString(3, m.nation);
      ps.setString(4, m.email);
      ps.setInt(5, m.age);
      int r = ps.executeUpdate();
      if (r == 0) throw new SQLException("No rows are inserted");
      else System.out.println(Color.green + "[성공: '" + m.name + "' 회원 등록됨]" + Color.reset);
      conn.commit();
    } catch (SQLException e) {
      System.err.println(Color.red + "[오류: DB INSERT 실패]" + Color.reset);
      System.err.println(Color.red + e.getMessage() + Color.reset);
    }
  }

  public void deleteMember(String name) {
    try {
      var ps = conn.prepareStatement("DELETE FROM JAVALINK.MMS_MEMBER WHERE NAME=?");
      ps.setString(1, name);
      int r = ps.executeUpdate();
      if (r == 0) throw new SQLException("No rows are deleted");
      else System.out.println(Color.green + "[성공: '" + name + "' 회원 삭제됨]" + Color.reset);
      conn.commit();
    } catch (SQLException e) {
      System.err.println(Color.red + "[오류: DB DELETE 실패]" + Color.reset);
      System.err.println(Color.red + e.getMessage() + Color.reset);
    }
  }

  public MMSMember getMember(String name) {
    try {
      var ps = conn.prepareStatement("SELECT ID, NAME, ADDR, NATION, EMAIL, AGE FROM JAVALINK.MMS_MEMBER WHERE NAME=?");
      ps.setString(1, name);
      var rs = ps.executeQuery();
      if (rs.next()) {
        int rId = rs.getInt(1);
        String rName = rs.getString(2);
        String rAddr = rs.getString(3);
        String rNation = rs.getString(4);
        String rEmail = rs.getString(5);
        int rAge = rs.getInt(6);
        return new MMSMember(rId, rName, rAddr, rNation, rEmail, rAge);
      } else {
        return null;
      }
    } catch (SQLException e) {
      System.err.println(Color.red + "[오류: DB SELECT 실패]" + Color.reset);
      System.err.println(Color.red + e.getMessage() + Color.reset);
    }
    return null;
  }

  public ArrayList<MMSMember> getMemberList() {
    ArrayList<MMSMember> arr = new ArrayList<>();
    try {
      var ps = conn.prepareStatement("SELECT ID, NAME, ADDR, NATION, EMAIL, AGE FROM JAVALINK.MMS_MEMBER");
      var rs = ps.executeQuery();
      while (rs.next()) {
        int rId = rs.getInt(1);
        String rName = rs.getString(2);
        String rAddr = rs.getString(3);
        String rNation = rs.getString(4);
        String rEmail = rs.getString(5);
        int rAge = rs.getInt(6);
        arr.add(new MMSMember(rId, rName, rAddr, rNation, rEmail, rAge));
      }
    } catch (SQLException e) {
      System.err.println(Color.red + "[오류: DB SELECT 실패]" + Color.reset);
      System.err.println(Color.red + e.getMessage() + Color.reset);
    }
    arr.sort(Comparator.comparingInt(m -> m.id));
    return arr;
  }

  public void updateMember(MMSMember oldMember, MMSMember newMember) {
    if (oldMember.equals(newMember)) {
      System.err.println(Color.red + "[오류: 갱신할 회원 정보가 없습니다]" + Color.reset);
      return;
    }
    try {
      var ps = conn.prepareStatement("UPDATE JAVALINK.MMS_MEMBER SET ADDR=?, NATION=?, EMAIL=?, AGE=? WHERE NAME=?");
      ps.setString(1, newMember.addr);
      ps.setString(2, newMember.nation);
      ps.setString(3, newMember.email);
      ps.setInt(4, newMember.age);
      ps.setString(5, oldMember.name);
      int r = ps.executeUpdate();
      if (r == 0) throw new SQLException("No rows are updated");
      else System.out.println(Color.green + "[성공: '" + oldMember.name + "' 회원 정보 갱신됨]" + Color.reset);
      conn.commit();
    } catch (SQLException e) {
      System.err.println(Color.red + "[오류: DB UPDATE 실패]" + Color.reset);
      System.err.println(Color.red + e.getMessage() + Color.reset);
    }
  }

  @Override
  public void close() {
    try {
      if (conn != null && !conn.isClosed()) {
        conn.close();
        System.out.println(Color.green + "[성공: DB 연결 종료됨]" + Color.reset);
      }
    } catch (SQLException e) {
      System.err.println(Color.red + "[오류: DB 연결 종료 실패]" + Color.reset);
      System.err.println(Color.red + e.getMessage() + Color.reset);
    }
  }
}
