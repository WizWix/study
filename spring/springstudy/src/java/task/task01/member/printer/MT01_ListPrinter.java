package task.task01.member.printer;

import lombok.Setter;
import task.task01.member.MT01_DAO;
import task.task01.member.MemberT01;

import java.util.Collection;

@Setter
public class MT01_ListPrinter {
  private MT01_DAO dao;
  private MT01_Printer printer;

  public void printAll() {
    Collection<MemberT01> ms = dao.selectAll();
    ms.forEach(printer::print);
  }
}
