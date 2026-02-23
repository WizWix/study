package task.proj01.proj01_ex.mms.member.action;

import task.proj01.proj01_ex.mms.member.dao.MemberDAO;
import task.proj01.proj01_ex.mms.member.db.JdbcUtil;
import task.proj01.proj01_ex.mms.member.svc.MemberRemoveService;
import task.proj01.proj01_ex.mms.member.vo.Member;
import task.proj01.proj01_ex.util.ConsoleUtil;

import java.util.Scanner;

public class MemberRemoveAction implements Action {
  @Override
  public void execute(Scanner sc) throws Exception {
    ConsoleUtil cu = new ConsoleUtil();
    var con = JdbcUtil.getConnection();
    var dao = new MemberDAO(con);
    Member m = dao.selectOldMember(cu.getMember(sc));
    MemberRemoveService rms = new MemberRemoveService();
    var r = rms.removeMember(m);
    if (r) cu.printRemoveSuccessMessage(m.name);
    else cu.printRemoveFailMessage(m.name);
  }
}
