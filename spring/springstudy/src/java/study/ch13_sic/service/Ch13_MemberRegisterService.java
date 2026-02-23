package study.ch13_sic.service;

import study.ch13_sic.Ch13_Member;
import study.ch13_sic.Ch13_MemberDao;
import study.ch13_sic.command.Ch13_RegisterRequest;
import study.ch13_sic.exception.Ch13_DuplicateMemberException;

import java.time.LocalDateTime;

public class Ch13_MemberRegisterService {
  private final Ch13_MemberDao memberDao;

  public Ch13_MemberRegisterService(Ch13_MemberDao memberDao) {
    this.memberDao = memberDao;
  }

  public Long regist(Ch13_RegisterRequest req) {
    Ch13_Member member = memberDao.selectByEmail(req.getEmail());
    if (member != null) throw new Ch13_DuplicateMemberException("dup email " + req.getEmail());
    Ch13_Member newMember = new Ch13_Member(req.getEmail(), req.getPassword(), req.getName(), LocalDateTime.now());
    memberDao.insert(newMember);
    return newMember.getId();
  }
}
