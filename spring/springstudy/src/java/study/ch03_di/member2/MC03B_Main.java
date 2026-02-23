package study.ch03_di.member2;

import helper.util.ScannerHelper;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.ch03_di.member2.printer.MC03B_InfoPrinter;
import study.ch03_di.member2.printer.MC03B_ListPrinter;
import study.ch03_di.member2.printer.MC03B_VersionPrinter;
import study.ch03_di.member2.service.MC03B_ChangePasswordService;
import study.ch03_di.member2.service.MC03B_RegisterService;

import java.util.List;

public class MC03B_Main {
  @SuppressWarnings("DuplicatedCode")
  public static void main(String[] args) {
    ConfigurableApplicationContext ctx = new AnnotationConfigApplicationContext(
        //MemberSC03AppContext1.class, // Not needed because of '@Import'
        MC03B_AppContext2.class,
        MC03B_AppContext3.class
    );
    boolean looper = true;
    while (looper) {
      System.out.println("==================================================");
      System.out.println("명령어 입력 (new, change, list, info, version, exit)");
      System.out.println("==================================================");
      System.out.print("선택> ");
      List<String> input = List.of(ScannerHelper.getString().split(" "));
      switch (input.getFirst()) {
        case "new" -> {
          if (input.size() < 5) {
            System.out.println("오류: 매개변수 개수가 충분하지 않습니다. (new <email> <name> <password> <password>)");
            continue;
          }
          String email = input.get(1);
          String name = input.get(2);
          String password1 = input.get(3);
          String password2 = input.get(4);
          if (!password1.equals(password2)) {
            System.out.println("오류: 비밀번호가 일치하지 않습니다.");
            continue;
          }
          var regsvc = (MC03B_RegisterService) ctx.getBean("mt01_memberRegSvc");
          regsvc.registerMember(email, password1, name);
        }
        case "change" -> {
          if (input.size() < 5) {
            System.out.println("오류: 매개변수 개수가 충분하지 않습니다. (change <email> <current password> <new password> <new password>)");
            continue;
          }
          String email = input.get(1);
          String curPassword = input.get(2);
          String newPassword1 = input.get(3);
          String newPassword2 = input.get(4);
          if (!newPassword1.equals(newPassword2)) {
            System.out.println("오류: 비밀번호가 일치하지 않습니다.");
            continue;
          }
          var chansvc = (MC03B_ChangePasswordService) ctx.getBean("mt01_changePwdSvc");
          chansvc.changePassword(email, curPassword, newPassword1);
        }
        case "list" -> {
          var lp = (MC03B_ListPrinter) ctx.getBean("mc04a_listPrinter");
          lp.printAll();
        }
        case "info" -> {
          if (input.size() < 2) {
            System.out.println("오류: 이메일을 입력해주세요.");
            continue;
          }
          String email = input.get(1);
          var ip = (MC03B_InfoPrinter) ctx.getBean("mc04a_infoPrinter");
          ip.printMemberInfo(email);
        }
        case "version" -> {
          var vp = (MC03B_VersionPrinter) ctx.getBean("mc04a_versionPrinter");
          vp.print();
        }
        case "exit" -> looper = false;
      }
    }
    ctx.close();
  }
}
