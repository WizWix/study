package study.ch03_di.member2.service;

import lombok.Setter;
import study.ch03_di.member2.MC03B_DAO;
import study.ch03_di.member2.MemberC03B;
import study.ch03_di.member2.exception.MC03B_NotFoundException;

@Setter
public class MC03B_ChangePasswordService {
  // @Autowired - As for using '@Autowired' to property, just use ctor.
  private MC03B_DAO memberDao;

  public void changePassword(String email, String oldPassword, String newPassword) {
    MemberC03B m = memberDao.selectByEmail(email);
    if (m == null) throw new MC03B_NotFoundException();
    m.changePassword(oldPassword, newPassword);
    memberDao.update(m);
  }
}
