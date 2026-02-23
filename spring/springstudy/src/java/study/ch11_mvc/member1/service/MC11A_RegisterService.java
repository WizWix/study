package study.ch11_mvc.member1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import study.ch11_mvc.member1.MC11A_DAO;
import study.ch11_mvc.member1.MemberC11A;
import study.ch11_mvc.member1.exception.MC11A_DuplicatedMemberException;
import study.ch11_mvc.member1.request.MC11A_RegisterRequest;

import java.time.LocalDateTime;

@Component
public class MC11A_RegisterService {
  private final Logger logger = LoggerFactory.getLogger(this.getClass());
  private final MC11A_DAO memberDao;

  public MC11A_RegisterService(MC11A_DAO memberDao) {
    this.memberDao = memberDao;
  }

  public long registerMember(MC11A_RegisterRequest regreq) {
    var mc = memberDao.selectByEmail(regreq.getEmail());
    if (mc != null) throw new MC11A_DuplicatedMemberException("Duplicated email '" + regreq.getEmail() + "' detected.");
    var mn = new MemberC11A(regreq.getEmail(), regreq.getPassword1(), regreq.getName());
    mn.setRegisterDateTime(LocalDateTime.now());
    memberDao.insert(mn);
    logger.info("'{}' 계정을 등록했습니다.", regreq.getEmail());
    return mn.getId();
  }
}
