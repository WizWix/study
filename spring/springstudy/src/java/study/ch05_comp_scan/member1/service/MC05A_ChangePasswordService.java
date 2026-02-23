package study.ch05_comp_scan.member1.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch05_comp_scan.member1.MC05A_DAO;
import study.ch05_comp_scan.member1.MemberC05A;
import study.ch05_comp_scan.member1.exception.MC05A_NotFoundException;

@Component
public class MC05A_ChangePasswordService {
  private final MC05A_DAO memberDao;

  public MC05A_ChangePasswordService(@Qualifier("MC05A_dao") MC05A_DAO memberDao) {
    this.memberDao = memberDao;
  }

  public void changePassword(String email, String oldPassword, String newPassword) {
    MemberC05A m = memberDao.selectByEmail(email);
    if (m == null) throw new MC05A_NotFoundException();
    m.changePassword(oldPassword, newPassword);
    memberDao.update(m);
  }
}
