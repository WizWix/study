package study.ch04_dai.member1.printer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import study.ch04_dai.member1.MC04A_DAO;

public class MC04A_InfoPrinter {
  @Qualifier("mc04a_dao")
  @Autowired
  private MC04A_DAO dao;
  @Autowired
  private MC04A_Printer printer;

  public void printMemberInfo(String email) {
    printer.print(dao.selectByEmail(email));
  }
}
