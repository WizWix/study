package task.task01.member.service;

import lombok.Setter;
import task.task01.member.MT01_DAO;
import task.task01.member.MemberT01;
import task.task01.member.exception.MT01_MemberNotFoundException;

@Setter
public class MT01_ChangePasswordService {
  private MT01_DAO memberDao;

  public void changePassword(String email, String oldPassword, String newPassword) {
    MemberT01 m = memberDao.selectByEmail(email);
    if (m == null) throw new MT01_MemberNotFoundException();
    m.changePassword(oldPassword, newPassword);
    memberDao.update(m);
  }
}
