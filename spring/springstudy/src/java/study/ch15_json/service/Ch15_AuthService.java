package study.ch15_json.service;

import lombok.Setter;
import study.ch15_json.Ch15_Member;
import study.ch15_json.Ch15_MemberDao;
import study.ch15_json.exception.Ch15_WrongIdPasswordException;
import study.ch15_json.session.Ch15_AuthInfo;

@Setter
public class Ch15_AuthService {
  private Ch15_MemberDao memberDao;

  public Ch15_AuthInfo authenticate(String email, String password) {
    Ch15_Member member = memberDao.selectByEmail(email);
    if (member == null) throw new Ch15_WrongIdPasswordException();
    if (!member.matchPassword(password)) throw new Ch15_WrongIdPasswordException();
    return new Ch15_AuthInfo(member.getId(), member.getEmail(), member.getName());
  }
}
