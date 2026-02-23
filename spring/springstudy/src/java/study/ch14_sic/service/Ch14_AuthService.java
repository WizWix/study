package study.ch14_sic.service;

import lombok.Setter;
import study.ch14_sic.Ch14_Member;
import study.ch14_sic.Ch14_MemberDao;
import study.ch14_sic.exception.Ch14_WrongIdPasswordException;
import study.ch14_sic.session.Ch14_AuthInfo;

@Setter
public class Ch14_AuthService {
  private Ch14_MemberDao memberDao;

  public Ch14_AuthInfo authenticate(String email, String password) {
    Ch14_Member member = memberDao.selectByEmail(email);
    if (member == null) throw new Ch14_WrongIdPasswordException();
    if (!member.matchPassword(password)) throw new Ch14_WrongIdPasswordException();
    return new Ch14_AuthInfo(member.getId(), member.getEmail(), member.getName());
  }
}
