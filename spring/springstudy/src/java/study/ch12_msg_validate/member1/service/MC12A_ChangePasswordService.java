package study.ch12_msg_validate.member1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import study.ch12_msg_validate.member1.MC12A_DAO;

@Component
public class MC12A_ChangePasswordService {
  private final MC12A_DAO d;
  private final Logger logger = LoggerFactory.getLogger(this.getClass());

  public MC12A_ChangePasswordService(@Qualifier("MC12A_dao") MC12A_DAO memberDao) {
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
