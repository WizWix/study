package task.task01.member.printer;

import lombok.Setter;
import task.task01.member.MT01_DAO;

@Setter
public class MT01_InfoPrinter {
  private MT01_DAO dao;
  private MT01_Printer printer;

  public void printMemberInfo(String email) {
    printer.print(dao.selectByEmail(email));
  }
}
