package task.proj01.proj01_ex.mms.member.dao;

import task.proj01.proj01_ex.mms.member.db.JdbcUtil;
import task.proj01.proj01_ex.mms.member.vo.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberDAO {
  Connection con;

  public MemberDAO(Connection con) {
    this.con = con;
  }

  // 1. member정보를 받아 DB에 저장
  @SuppressWarnings("CallToPrintStackTrace")
  public int insertNewMember(Member newMember) { // 진행4
    int insertCount = 0;
    PreparedStatement pstmt = null;
    System.out.println("before1");
    String sql = "INSERT INTO mms_member VALUES(mms_member_id_seq.nextval,?,?,?,?,?)";
    try {
      pstmt = con.prepareStatement(sql);
      pstmt.setString(1, newMember.name);
      pstmt.setString(2, newMember.addr);
      pstmt.setString(3, newMember.nation);
      pstmt.setString(4, newMember.email);
      pstmt.setInt(5, newMember.age);
      System.out.println("before2");
      insertCount = pstmt.executeUpdate();// 저장성공
    } catch (SQLException e) {
      e.printStackTrace();
    } finally {
      try {
        if (pstmt != null) JdbcUtil.close(pstmt);
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
    return insertCount;
  }

  // 2.DB=>Member :all
  public ArrayList<Member> selectMemberList() {
    ArrayList<Member> ma = new ArrayList<>();
    try {
      String sql = "SELECT * FROM mms_member";
      var ps = con.prepareStatement(sql);
      var rs = ps.executeQuery();
      while (rs.next()) {
        Member m = new Member(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5));
      }
    } catch (SQLException ignored) {}
    return ma;
  }

  // 2.DB=>Member :one
  public Member selectOldMember(String name) {
    try {
      String sql = "SELECT * FROM mms_member WHERE name=?";
      var ps = con.prepareStatement(sql);
      ps.setString(1, name);
      var rs = ps.executeQuery();
      if (rs.next()) return new Member(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5));
    } catch (SQLException ignored) {}
    return null;
  }

  // 3. DB수정
  public int updateMember(Member updateMember) {
    try {
      String sql = "UPDATE mms_member SET addr=?, nation=?, email=?, age=? WHERE name=?";
      var ps = con.prepareStatement(sql);
      return ps.executeUpdate();
    } catch (SQLException ignored) {}
    return 0;
  }

  // 4.DB삭제
  public int deleteMember(String name) {
    try {
      String sql = "DELETE FROM mms_member WHERE name=?";
      var ps = con.prepareStatement(sql);
      return ps.executeUpdate();
    } catch (SQLException ignored) {}
    return 0;
  }
}
