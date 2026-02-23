package study.ch06_lifecycle.member1.printer;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch06_lifecycle.member1.MC06A_DAO;

@Component
public class MC06A_InfoPrinter {
  private final MC06A_DAO dao;
  private final MC06A_Printer printer;

  public MC06A_InfoPrinter(@Qualifier("MC06A_dao") MC06A_DAO dao, MC06A_Printer printer) {
    this.dao = dao;
    this.printer = printer;
  }

  public void printMemberInfo(String email) {
    var m = dao.selectByEmail(email);
    if (m == null) printer.print("오류: 해당하는 계정이 없습니다.");
    else printer.print(dao.selectByEmail(email));
  }
}
