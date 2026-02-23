package study.ch06_lifecycle.member1.printer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch06_lifecycle.member1.MC06A_DAO;
import study.ch06_lifecycle.member1.MemberC05A;

import java.util.Collection;

@Component
//@Component("MC06A_listPrinter")
public class MC06A_ListPrinter {
  // @Autowired - As for using '@Autowired' to property, just use ctor.
  private MC06A_DAO dao;
  private MC06A_Printer printer;

  public MC06A_ListPrinter(@Qualifier("MC06A_dao") MC06A_DAO dao, MC06A_Printer printer) {
    this.dao = dao;
    this.printer = printer;
  }

  public void printAll() {
    Collection<MemberC05A> ms = dao.selectAll();
    ms.forEach(printer::print);
  }

  @Autowired
  public void setDao(@Qualifier("MC06A_dao") MC06A_DAO dao) {
    this.dao = dao;
  }

  @Autowired
  public void setPrinter(MC06A_Printer printer) {
    this.printer = printer;
  }
}
