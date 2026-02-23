package task.proj01.proj01_ex.mms.member.action;

import task.proj01.proj01_ex.mms.member.svc.MemberListService;
import task.proj01.proj01_ex.util.ConsoleUtil;

import java.util.Scanner;

// 2. 회원목록 보기
public class MemberListAction implements Action {
  @Override
  public void execute(Scanner sc) throws Exception {
    ConsoleUtil cu = new ConsoleUtil();
    MemberListService mls = new MemberListService();
    var ma = mls.listMember();
    cu.printMemberList(ma);
  }
}
