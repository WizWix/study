package study.ch08_db.member1.printer;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch08_db.member1.MC08A_DAO;
import study.ch08_db.member1.exception.MC08A_MemberNotFoundException;

@Component
public class MC08A_InfoPrinter {
  private final MC08A_DAO dao;
  private final MC08A_Printer printer;

  public MC08A_InfoPrinter(@Qualifier("MC08A_dao") MC08A_DAO dao, MC08A_Printer printer) {
    this.dao = dao;
    this.printer = printer;
  }

  public void printMemberInfo(String email) {
    try {
      printer.print(dao.selectByEmail(email));
    } catch (MC08A_MemberNotFoundException e) {
      printer.print("오류: 해당하는 계정이 없습니다.");
    }
  }
}
