package study.ch05_comp_scan.member1.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch05_comp_scan.member1.MC05A_DAO;
import study.ch05_comp_scan.member1.MemberC05A;

@Component
public class MC05A_RegisterService {
  private final MC05A_DAO memberDao;

  public MC05A_RegisterService(@Qualifier("MC05A_dao") MC05A_DAO memberDao) {
    this.memberDao = memberDao;
  }

  public void registerMember(String email, String password, String name) {
    MemberC05A m = new MemberC05A(email, password, name);
    memberDao.insert(m);
  }
}
