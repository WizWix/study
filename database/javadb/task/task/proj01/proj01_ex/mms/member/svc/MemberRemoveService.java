package task.proj01.proj01_ex.mms.member.svc;

import task.proj01.proj01_ex.mms.member.dao.MemberDAO;
import task.proj01.proj01_ex.mms.member.db.JdbcUtil;
import task.proj01.proj01_ex.mms.member.vo.Member;

import java.sql.Connection;

public class MemberRemoveService {
  public boolean removeMember(Member m) {
    boolean isSuccess = false;
    Connection con = JdbcUtil.getConnection();
    MemberDAO dao = new MemberDAO(con);
    var r = dao.deleteMember(m.name);
    if (r > 0) {
      JdbcUtil.commit(con);
      isSuccess = true;
    } else {
      JdbcUtil.rollback(con);
    }
    return isSuccess;
  }
}
