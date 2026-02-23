package study.ch06_lifecycle.member1.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.ch06_lifecycle.member1.MC06A_DAO;
import study.ch06_lifecycle.member1.MemberC05A;
import study.ch06_lifecycle.member1.exception.MC06A_NotFoundException;

@Component
public class MC06A_ChangePasswordService {
  private final MC06A_DAO memberDao;

  public MC06A_ChangePasswordService(@Qualifier("MC06A_dao") MC06A_DAO memberDao) {
    this.memberDao = memberDao;
  }

  public void changePassword(String email, String oldPassword, String newPassword) {
    MemberC05A m = memberDao.selectByEmail(email);
    if (m == null) throw new MC06A_NotFoundException();
    m.changePassword(oldPassword, newPassword);
    memberDao.update(m);
  }
}
