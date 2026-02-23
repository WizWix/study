package task.proj01.proj01_ex.mms.member.ui;

import task.proj01.proj01_ex.mms.member.action.Action;
import task.proj01.proj01_ex.mms.member.action.MemberAddAction;
import task.proj01.proj01_ex.mms.member.action.MemberListAction;
import task.proj01.proj01_ex.mms.member.action.MemberModifyAction;
import task.proj01.proj01_ex.mms.member.action.MemberRemoveAction;
import task.proj01.proj01_ex.mms.member.controller.MemberController;

import java.util.Scanner;

public class MemberUI {
  public static void main(String[] args) {
    boolean isStop = false;
    MemberController memberController = new MemberController();
    Scanner sc = new Scanner(System.in);
    do {
      System.out.println("=====회원관리 프로그램=====");
      System.out.println("1.회원등록");
      System.out.println("2.회원목록보기");
      System.out.println("3.회원정보수정");
      System.out.println("4.회원정보삭제");
      System.out.println("5.프로그램종료");
      System.out.print("메뉴번호 : ");
      int menu = sc.nextInt();// 1,2,3,4,5
      Action action = null;

      switch (menu) {
      case 1:
        action = new MemberAddAction();// 진행1
        break;
      case 2:
        action = new MemberListAction();
        break;
      case 3:
        action = new MemberModifyAction();
        break;
      case 4:
        action = new MemberRemoveAction();
        break;
      case 5:
        System.out.println("프로그램 종료");
        isStop = true;
        break;
      default:
        break;
      }
      if (action != null) { memberController.processRequest(action, sc); }
    } while (!isStop);
  }
}
