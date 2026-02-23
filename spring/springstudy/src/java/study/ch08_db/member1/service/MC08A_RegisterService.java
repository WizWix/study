package study.ch08_db.member1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import study.ch08_db.member1.MC08A_DAO;
import study.ch08_db.member1.MemberC08A;
import study.ch08_db.member1.exception.MC08A_MemberInsertionFailedException;

import java.time.LocalDateTime;

@Component
public class MC08A_RegisterService {
  private final Logger logger = LoggerFactory.getLogger(this.getClass());
  private final MC08A_DAO memberDao;

  public MC08A_RegisterService(@Qualifier("MC08A_dao") MC08A_DAO memberDao) {
    this.memberDao = memberDao;
  }

  @Transactional
  public long registerMember(String email, String password, String name) {
    MemberC08A m = new MemberC08A(email, password, name);
    m.setRegisterDateTime(LocalDateTime.now());
    long r = memberDao.insert(m);
    logger.info("'{}' 계정을 등록했습니다.", email);
    return r;
  }
}
