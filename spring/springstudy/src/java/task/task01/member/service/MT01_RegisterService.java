package task.task01.member.service;

import lombok.Setter;
import task.task01.member.MT01_DAO;
import task.task01.member.MemberT01;

@Setter
public class MT01_RegisterService {
  private MT01_DAO memberDao;

  public void registerMember(String email, String password, String name) {
    MemberT01 m = new MemberT01(email, password, name);
    memberDao.insert(m);
  }
}
