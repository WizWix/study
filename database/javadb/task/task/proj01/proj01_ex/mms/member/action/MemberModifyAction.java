package task.proj01.proj01_ex.mms.member.action;

import task.proj01.proj01_ex.mms.member.dao.MemberDAO;
import task.proj01.proj01_ex.mms.member.db.JdbcUtil;
import task.proj01.proj01_ex.mms.member.svc.MemberModifyService;
import task.proj01.proj01_ex.util.ConsoleUtil;

import java.sql.Connection;
import java.util.Scanner;

// 3. 회원 수정
public class MemberModifyAction implements Action {
  @Override
  public void execute(Scanner sc) throws Exception {
    ConsoleUtil cu = new ConsoleUtil();
    Connection con = JdbcUtil.getConnection();
    var dao = new MemberDAO(con);
    var om = dao.selectOldMember(cu.getMember(sc));
    var nm = cu.getUpdateMember(sc, om);
    var mms = new MemberModifyService();
    var r = mms.modifyMember(nm);
    if (r) cu.printModifySuccessMessage(nm);
    else cu.printModifyFailMessage(nm);
  }
}
