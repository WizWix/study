package study.ch15_json.service;

import lombok.Setter;
import org.springframework.transaction.annotation.Transactional;
import study.ch15_json.Ch15_Member;
import study.ch15_json.Ch15_MemberDao;
import study.ch15_json.exception.Ch15_MemberNotFoundException;

public class Ch15_ChangePasswordService {
  @Setter
  private Ch15_MemberDao memberDao;

  @Transactional("Ch15_PlatformTransactionManager")
  public void changePassword(String email, String oldPwd, String newPwd) {
    Ch15_Member member = memberDao.selectByEmail(email);
    if (member == null) throw new Ch15_MemberNotFoundException();
    member.changePassword(oldPwd, newPwd);
    memberDao.update(member);
  }
}
