package study.ch08_db.member1.printer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch08_db.member1.MC08A_DAO;
import study.ch08_db.member1.exception.MC08A_MemberNotFoundException;

@Component
//@Component("MC08A_listPrinter")
public class MC08A_ListPrinter {
  // @Autowired - As for using '@Autowired' to property, just use ctor.
  private MC08A_DAO dao;
  private MC08A_Printer printer;

  public MC08A_ListPrinter(@Qualifier("MC08A_dao") MC08A_DAO dao, MC08A_Printer printer) {
    this.dao = dao;
    this.printer = printer;
  }

  public void printAll() {
    try {
      var ms = dao.selectAll();
      System.out.println("계정 갯수: " + dao.count());
      ms.forEach(printer::print);
    } catch (MC08A_MemberNotFoundException e) {
      System.err.println("오류: 목록이 비어있습니다.");
    }
  }

  @Autowired
  public void setDao(@Qualifier("MC08A_dao") MC08A_DAO dao) {
    this.dao = dao;
  }

  @Autowired
  public void setPrinter(MC08A_Printer printer) {
    this.printer = printer;
  }
}
