package study.ch05_comp_scan.member1;

import helper.util.ScannerHelper;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.ch05_comp_scan.member1.printer.MC05A_InfoPrinter;
import study.ch05_comp_scan.member1.printer.MC05A_ListPrinter;
import study.ch05_comp_scan.member1.printer.MC05A_VersionPrinter;
import study.ch05_comp_scan.member1.service.MC05A_ChangePasswordService;
import study.ch05_comp_scan.member1.service.MC05A_RegisterService;

import java.util.List;

public class MC05A_Main {
  public static void main(String[] args) {
    // 컨테이너 초기화
    ConfigurableApplicationContext ctx = new AnnotationConfigApplicationContext(MC05A_AppContext.class);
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
          var regsvc = ctx.getBean(MC05A_RegisterService.class);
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
          var chansvc = ctx.getBean(MC05A_ChangePasswordService.class);
          chansvc.changePassword(email, curPassword, newPassword1);
        }
        case "list" -> {
          var lp = ctx.getBean(MC05A_ListPrinter.class);
          lp.printAll();
        }
        case "info" -> {
          if (input.size() < 2) {
            System.out.println("오류: 이메일을 입력해주세요.");
            continue;
          }
          String email = input.get(1);
          var ip = ctx.getBean(MC05A_InfoPrinter.class);
          ip.printMemberInfo(email);
        }
        case "version" -> {
          var vp = ctx.getBean(MC05A_VersionPrinter.class);
          vp.print();
        }
        case "exit" -> looper = false;
      }
    }
    // 컨테이너 종료
    ctx.close();
  }
}
