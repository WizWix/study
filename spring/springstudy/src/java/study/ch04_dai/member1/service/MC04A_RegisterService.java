package study.ch04_dai.member1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import study.ch04_dai.member1.MC04A_DAO;
import study.ch04_dai.member1.MemberC04A;

public class MC04A_RegisterService {
  @Qualifier("mc04a_dao")
  @Autowired
  private MC04A_DAO memberDao;

  public void registerMember(String email, String password, String name) {
    MemberC04A m = new MemberC04A(email, password, name);
    memberDao.insert(m);
  }
}
