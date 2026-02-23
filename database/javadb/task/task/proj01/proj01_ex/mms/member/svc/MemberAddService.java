package task.proj01.proj01_ex.mms.member.svc;

import task.proj01.proj01_ex.mms.member.dao.MemberDAO;
import task.proj01.proj01_ex.mms.member.db.JdbcUtil;
import task.proj01.proj01_ex.mms.member.vo.Member;

import java.sql.Connection;

public class MemberAddService {
  public boolean addMember(Member newMember) throws Exception {
    boolean isInsertSuccess = false;
    Connection con = JdbcUtil.getConnection();
    MemberDAO memberDAO = new MemberDAO(con);
    int insertCount = memberDAO.insertNewMember(newMember);// 진행3, 진행5
    System.out.println("insertCount: " + insertCount);
    if (insertCount > 0) {
      JdbcUtil.commit(con);// 완전저장
      isInsertSuccess = true;
    } else {
      JdbcUtil.rollback(con);// 저장 철회
    }
    JdbcUtil.close(con);
    return isInsertSuccess; // true
  }
}
