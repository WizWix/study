package study.ch08_db.member1;

import helper.util.ScannerHelper;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.transaction.annotation.Transactional;
import study.ch08_db.member1.printer.MC08A_InfoPrinter;
import study.ch08_db.member1.printer.MC08A_ListPrinter;
import study.ch08_db.member1.printer.MC08A_VersionPrinter;
import study.ch08_db.member1.service.MC08A_ChangePasswordService;
import study.ch08_db.member1.service.MC08A_RegisterService;
import study.ch08_db.member1.service.MC08A_TransactionFacadeService;

import java.util.List;

public class MC08A_Main {
  public static void main(String[] args) {
    // 컨테이너 초기화
    ConfigurableApplicationContext ctx = new AnnotationConfigApplicationContext(MC08A_AppContext.class);
    boolean looper = true;
    while (looper) {
      System.out.println("==================================================");
      System.out.println("명령어 입력 (new, change, list, info, version, exit)");
      System.out.println("==================================================");
      System.out.print("선택> ");
      List<String> input = List.of(ScannerHelper.getString().split(" "));
      switch (input.getFirst()) {
        case "new" -> commandNew(ctx, input);
        case "change" -> commandChange(ctx, input);
        case "list" -> commandList(ctx);
        case "info" -> commandInfo(ctx, input);
        case "version" -> commandVersion(ctx);
        case "exit" -> looper = false;
        case "test" -> commandTest(ctx);
      }
    }
    // 컨테이너 종료
    ctx.close();
  }

  private static void commandNew(ConfigurableApplicationContext ctx, List<String> input) {
    if (input.size() < 5) {
      System.out.println("오류: 매개변수 개수가 충분하지 않습니다. (new <email> <name> <password> <password>)");
      return;
    }
    String email = input.get(1);
    String name = input.get(2);
    String password1 = input.get(3);
    String password2 = input.get(4);
    if (!password1.equals(password2)) {
      System.out.println("오류: 비밀번호가 일치하지 않습니다.");
      return;
    }
    var regsvc = ctx.getBean(MC08A_RegisterService.class);
    long r = regsvc.registerMember(email, password1, name);
    if (r >= 0) System.out.println("새 계정의 ID: " + r);
  }

  private static void commandChange(ConfigurableApplicationContext ctx, List<String> input) {
    if (input.size() < 5) {
      System.out.println("오류: 매개변수 개수가 충분하지 않습니다. (change <email> <current password> <new password> <new password>)");
      return;
    }
    String email = input.get(1);
    String curPassword = input.get(2);
    String newPassword1 = input.get(3);
    String newPassword2 = input.get(4);
    if (!newPassword1.equals(newPassword2)) {
      System.out.println("오류: 비밀번호가 일치하지 않습니다.");
      return;
    }
    var chansvc = ctx.getBean(MC08A_ChangePasswordService.class);
    chansvc.changePassword(email, curPassword, newPassword1);
  }

  private static void commandList(ConfigurableApplicationContext ctx) {
    var lp = ctx.getBean(MC08A_ListPrinter.class);
    lp.printAll();
  }

  private static void commandInfo(ConfigurableApplicationContext ctx, List<String> input) {
    if (input.size() < 2) {
      System.out.println("오류: 이메일을 입력해주세요.");
      return;
    }
    String email = input.get(1);
    var ip = ctx.getBean(MC08A_InfoPrinter.class);
    ip.printMemberInfo(email);
  }

  private static void commandVersion(ConfigurableApplicationContext ctx) {
    var vp = ctx.getBean(MC08A_VersionPrinter.class);
    vp.print();
  }

  private static void commandTest(ConfigurableApplicationContext ctx) {
    var fs = ctx.getBean(MC08A_TransactionFacadeService.class);
    fs.executeCommand();
  }
}
