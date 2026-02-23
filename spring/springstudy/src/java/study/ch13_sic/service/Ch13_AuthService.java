package study.ch13_sic.service;

import lombok.Setter;
import study.ch13_sic.Ch13_Member;
import study.ch13_sic.Ch13_MemberDao;
import study.ch13_sic.exception.Ch13_WrongIdPasswordException;
import study.ch13_sic.session.Ch13_AuthInfo;

@Setter
public class Ch13_AuthService {
  private Ch13_MemberDao memberDao;

  public Ch13_AuthInfo authenticate(String email, String password) {
    Ch13_Member member = memberDao.selectByEmail(email);
    if (member == null) throw new Ch13_WrongIdPasswordException();
    if (!member.matchPassword(password)) throw new Ch13_WrongIdPasswordException();
    return new Ch13_AuthInfo(member.getId(), member.getEmail(), member.getName());
  }
}
