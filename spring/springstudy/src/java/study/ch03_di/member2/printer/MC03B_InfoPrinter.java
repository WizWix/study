package study.ch03_di.member2.printer;

import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import study.ch03_di.member2.MC03B_DAO;

@Setter
public class MC03B_InfoPrinter {
  // @Autowired - As for using '@Autowired' to property, just use ctor.
  private MC03B_DAO dao;
  private MC03B_Printer printer;

  public void printMemberInfo(String email) {
    printer.print(dao.selectByEmail(email));
  }

  @Autowired
  public void setMemberDao(@Qualifier("mc03b_dao") MC03B_DAO dao) {
    this.dao = dao;
  }
}
