package study.ch05_comp_scan.member1.printer;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch05_comp_scan.member1.MC05A_DAO;

@Component
public class MC05A_InfoPrinter {
  private final MC05A_DAO dao;
  private final MC05A_Printer printer;

  public MC05A_InfoPrinter(@Qualifier("MC05A_dao") MC05A_DAO dao, MC05A_Printer printer) {
    this.dao = dao;
    this.printer = printer;
  }

  public void printMemberInfo(String email) {
    var m = dao.selectByEmail(email);
    if (m == null) printer.print("오류: 해당하는 계정이 없습니다.");
    else printer.print(dao.selectByEmail(email));
  }
}
