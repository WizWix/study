package task.proj01.proj01_ex.mms.member.svc;

import task.proj01.proj01_ex.mms.member.dao.MemberDAO;
import task.proj01.proj01_ex.mms.member.db.JdbcUtil;
import task.proj01.proj01_ex.mms.member.vo.Member;

import java.sql.Connection;

public class MemberModifyService {
  public boolean modifyMember(Member newMember) {
    boolean isSuccess = false;
    Connection con = JdbcUtil.getConnection();
    MemberDAO dao = new MemberDAO(con);
    int updateCount = dao.updateMember(newMember);
    if (updateCount > 0) {
      JdbcUtil.commit(con);
      isSuccess = true;
    } else {
      JdbcUtil.rollback(con);
    }
    JdbcUtil.close(con);
    return isSuccess;
  }
}
