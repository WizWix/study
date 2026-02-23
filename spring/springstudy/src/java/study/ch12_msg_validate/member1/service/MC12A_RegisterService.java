package study.ch12_msg_validate.member1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import study.ch12_msg_validate.member1.MC12A_DAO;
import study.ch12_msg_validate.member1.MemberC12A;
import study.ch12_msg_validate.member1.exception.MC12A_DuplicatedMemberException;
import study.ch12_msg_validate.member1.request.MC12A_RegisterRequest;

import java.time.LocalDateTime;

@Component
public class MC12A_RegisterService {
  private final Logger logger = LoggerFactory.getLogger(this.getClass());
  private final MC12A_DAO memberDao;

  public MC12A_RegisterService(@Qualifier("MC12A_dao") MC12A_DAO memberDao) {
    this.memberDao = memberDao;
  }

  public long registerMember(MC12A_RegisterRequest regreq) {
    var mc = memberDao.selectByEmail(regreq.getEmail());
    if (mc != null) throw new MC12A_DuplicatedMemberException("Duplicated email '" + regreq.getEmail() + "' detected.");
    var mn = new MemberC12A(regreq.getEmail(), regreq.getPassword1(), regreq.getName());
    mn.setRegisterDateTime(LocalDateTime.now());
    memberDao.insert(mn);
    logger.info("'{}' 계정을 등록했습니다.", regreq.getEmail());
    return mn.getId();
  }
}
