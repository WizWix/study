package study.ch03_di.member2.service;

import lombok.Setter;
import study.ch03_di.member2.MC03B_DAO;
import study.ch03_di.member2.MemberC03B;

@Setter
public class MC03B_RegisterService {
  // @Autowired - As for using '@Autowired' to property, just use ctor.
  private MC03B_DAO memberDao;

  public void registerMember(String email, String password, String name) {
    MemberC03B m = new MemberC03B(email, password, name);
    memberDao.insert(m);
  }
}
