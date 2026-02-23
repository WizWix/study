package study.ch13_sic.service;

import lombok.Setter;
import org.springframework.transaction.annotation.Transactional;
import study.ch13_sic.Ch13_Member;
import study.ch13_sic.Ch13_MemberDao;
import study.ch13_sic.exception.Ch13_MemberNotFoundException;

public class Ch13_ChangePasswordService {
  @Setter
  private Ch13_MemberDao memberDao;

  @Transactional("Ch13_PlatformTransactionManager")
  public void changePassword(String email, String oldPwd, String newPwd) {
    Ch13_Member member = memberDao.selectByEmail(email);
    if (member == null) throw new Ch13_MemberNotFoundException();
    member.changePassword(oldPwd, newPwd);
    memberDao.update(member);
  }
}
