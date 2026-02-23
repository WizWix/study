package study.ch14_sic.service;

import lombok.Setter;
import org.springframework.transaction.annotation.Transactional;
import study.ch14_sic.Ch14_Member;
import study.ch14_sic.Ch14_MemberDao;
import study.ch14_sic.exception.Ch14_MemberNotFoundException;

public class Ch14_ChangePasswordService {
  @Setter
  private Ch14_MemberDao memberDao;

  @Transactional("Ch14_PlatformTransactionManager")
  public void changePassword(String email, String oldPwd, String newPwd) {
    Ch14_Member member = memberDao.selectByEmail(email);
    if (member == null) throw new Ch14_MemberNotFoundException();
    member.changePassword(oldPwd, newPwd);
    memberDao.update(member);
  }
}
