package study.ch05_comp_scan.member1.printer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch05_comp_scan.member1.MC05A_DAO;
import study.ch05_comp_scan.member1.MemberC05A;

import java.util.Collection;

@Component
//@Component("MC05A_listPrinter")
public class MC05A_ListPrinter {
  // @Autowired - As for using '@Autowired' to property, just use ctor.
  private MC05A_DAO dao;
  private MC05A_Printer printer;

  public MC05A_ListPrinter(@Qualifier("MC05A_dao") MC05A_DAO dao, MC05A_Printer printer) {
    this.dao = dao;
    this.printer = printer;
  }

  public void printAll() {
    Collection<MemberC05A> ms = dao.selectAll();
    ms.forEach(printer::print);
  }

  @Autowired
  public void setDao(@Qualifier("MC05A_dao") MC05A_DAO dao) {
    this.dao = dao;
  }

  @Autowired
  public void setPrinter(MC05A_Printer printer) {
    this.printer = printer;
  }
}
