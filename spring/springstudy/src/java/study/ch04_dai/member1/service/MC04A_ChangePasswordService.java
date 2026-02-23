package study.ch04_dai.member1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import study.ch04_dai.member1.MC04A_DAO;
import study.ch04_dai.member1.MemberC04A;
import study.ch04_dai.member1.exception.MC04A_NotFoundException;

public class MC04A_ChangePasswordService {
  @Qualifier("mc04a_dao")
  @Autowired
  private MC04A_DAO memberDao;

  public void changePassword(String email, String oldPassword, String newPassword) {
    MemberC04A m = memberDao.selectByEmail(email);
    if (m == null) throw new MC04A_NotFoundException();
    m.changePassword(oldPassword, newPassword);
    memberDao.update(m);
  }
}
