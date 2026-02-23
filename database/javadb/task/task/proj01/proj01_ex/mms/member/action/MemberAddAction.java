package task.proj01.proj01_ex.mms.member.action;

import task.proj01.proj01_ex.mms.member.svc.MemberAddService;
import task.proj01.proj01_ex.mms.member.vo.Member;
import task.proj01.proj01_ex.util.ConsoleUtil;

import java.util.Scanner;

// 1. 회원등록
public class MemberAddAction implements Action {
  // 입력을 받고 DB에 저장
  @Override
  public void execute(Scanner sc) throws Exception {
    ConsoleUtil cu = new ConsoleUtil();
    Member newMember = cu.getNewMember(sc);// 저장
    MemberAddService memberAddService = new MemberAddService();// 진행2
    boolean isAddSuccess = memberAddService.addMember(newMember);// 진행6: true
    if (isAddSuccess)
      cu.printAddSuccessMessage(newMember);
    else
      cu.printAddFailMessage(newMember);
  }
}
