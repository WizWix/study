package study.ch03_di.member2.printer;

import lombok.Setter;
import study.ch03_di.member2.MC03B_DAO;
import study.ch03_di.member2.MemberC03B;

import java.util.Collection;

@Setter
public class MC03B_ListPrinter {
  // @Autowired - As for using '@Autowired' to property, just use ctor.
  private MC03B_DAO dao;
  private MC03B_Printer printer;

  public void printAll() {
    Collection<MemberC03B> ms = dao.selectAll();
    ms.forEach(printer::print);
  }
}
