package study.ch08_db.member1.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import study.ch08_db.member1.MC08A_DAO;
import study.ch08_db.member1.printer.MC08A_InfoPrinter;

@Component
public class MC08A_TransactionFacadeService {
  private final MC08A_DAO dao;
  private final MC08A_RegisterService regsvc;
  private final MC08A_InfoPrinter ip;
  private final MC08A_ChangePasswordService chansvc;

  public MC08A_TransactionFacadeService(@Qualifier("MC08A_dao") MC08A_DAO dao, MC08A_RegisterService regsvc, MC08A_InfoPrinter ip, MC08A_ChangePasswordService chansvc) {
    this.dao = dao;
    this.regsvc = regsvc;
    this.ip = ip;
    this.chansvc = chansvc;
  }

  @Transactional
  public void executeCommand() {
    dao.selectAll().forEach(m -> ip.printMemberInfo(m.getEmail()));
    regsvc.registerMember("testemail@email.com", "pwbdiodoijeifowijdioko", "FDLOKJOWINJDOIFJOIKJ");
    dao.selectAll().forEach(m -> ip.printMemberInfo(m.getEmail()));
    chansvc.changePassword("testemail@email.com", "pwbdiodoijeifowijdioko", "fdsaljkljksdafalk;sda");
    ip.printMemberInfo("testemail@email.com");
  }
}
