package study.ch14_sic.service;

import study.ch14_sic.Ch14_Member;
import study.ch14_sic.Ch14_MemberDao;
import study.ch14_sic.command.Ch14_RegisterRequest;
import study.ch14_sic.exception.Ch14_DuplicateMemberException;

import java.time.LocalDateTime;

public class Ch14_MemberRegisterService {
  private final Ch14_MemberDao memberDao;

  public Ch14_MemberRegisterService(Ch14_MemberDao memberDao) {
    this.memberDao = memberDao;
  }

  public Long regist(Ch14_RegisterRequest req) {
    Ch14_Member member = memberDao.selectByEmail(req.getEmail());
    if (member != null) throw new Ch14_DuplicateMemberException("dup email " + req.getEmail());
    Ch14_Member newMember = new Ch14_Member(req.getEmail(), req.getPassword(), req.getName(), LocalDateTime.now());
    memberDao.insert(newMember);
    return newMember.getId();
  }
}
