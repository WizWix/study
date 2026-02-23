package study.ch06_lifecycle.member1.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch06_lifecycle.member1.MC06A_DAO;
import study.ch06_lifecycle.member1.MemberC05A;

@Component
public class MC06A_RegisterService {
  private final MC06A_DAO memberDao;

  public MC06A_RegisterService(@Qualifier("MC06A_dao") MC06A_DAO memberDao) {
    this.memberDao = memberDao;
  }

  public void registerMember(String email, String password, String name) {
    MemberC05A m = new MemberC05A(email, password, name);
    memberDao.insert(m);
  }
}
