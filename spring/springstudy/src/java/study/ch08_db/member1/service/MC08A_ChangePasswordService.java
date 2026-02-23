package study.ch08_db.member1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import study.ch08_db.member1.MC08A_DAO;
import study.ch08_db.member1.exception.MC08A_MemberNotFoundException;
import study.ch08_db.member1.exception.MC08A_MemberUpdateFailedException;

@Component
public class MC08A_ChangePasswordService {
  private final Logger logger = LoggerFactory.getLogger(this.getClass());
  private final MC08A_DAO d;

  public MC08A_ChangePasswordService(@Qualifier("MC08A_dao") MC08A_DAO memberDao) {
    this.d = memberDao;
  }

  @Transactional
  public void changePassword(String email, String oldPassword, String newPassword) {
    var m = d.selectByEmail(email);
    m.changePassword(oldPassword, newPassword);
    d.update(m);
    logger.info("'{}' 계정의 비밀번호가 변경되었습니다.", email);
  }
}
