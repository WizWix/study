package study.ch04_dai.member1.printer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import study.ch04_dai.member1.MC04A_DAO;
import study.ch04_dai.member1.MemberC04A;

import java.util.Collection;

public class MC04A_ListPrinter {
  // @Autowired - As for using '@Autowired' to property, just use ctor.
  @Qualifier("mc04a_dao")
  @Autowired
  private MC04A_DAO dao;
  @Autowired
  private MC04A_Printer printer;

  public void printAll() {
    Collection<MemberC04A> ms = dao.selectAll();
    ms.forEach(printer::print);
  }

  @Autowired
  public void setDao(@Qualifier("mc04a_dao") MC04A_DAO dao) {
    this.dao = dao;
  }

  @Autowired
  public void setPrinter(MC04A_Printer printer) {
    this.printer = printer;
  }
}
