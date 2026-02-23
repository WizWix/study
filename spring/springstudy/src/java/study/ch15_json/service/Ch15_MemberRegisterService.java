package study.ch15_json.service;

import study.ch15_json.Ch15_Member;
import study.ch15_json.Ch15_MemberDao;
import study.ch15_json.command.Ch15_RegisterRequest;
import study.ch15_json.exception.Ch15_DuplicateMemberException;

import java.time.LocalDateTime;

public class Ch15_MemberRegisterService {
  private final Ch15_MemberDao memberDao;

  public Ch15_MemberRegisterService(Ch15_MemberDao memberDao) {
    this.memberDao = memberDao;
  }

  public Long regist(Ch15_RegisterRequest req) {
    Ch15_Member member = memberDao.selectByEmail(req.getEmail());
    if (member != null) throw new Ch15_DuplicateMemberException("dup email " + req.getEmail());
    Ch15_Member newMember = new Ch15_Member(req.getEmail(), req.getPassword(), req.getName(), LocalDateTime.now());
    memberDao.insert(newMember);
    return newMember.getId();
  }
}
