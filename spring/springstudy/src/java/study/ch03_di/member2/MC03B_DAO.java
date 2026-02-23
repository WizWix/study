package study.ch03_di.member2;

import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class MC03B_DAO {
  private static long nextId = 0;
  private final Map<String, MemberC03B> map = new HashMap<>();

  public MemberC03B selectByEmail(String email) {
    return map.get(email);
  }

  public void insert(MemberC03B member) {
    if (member.getId() == 0) member.setId(nextId++);
    member.setRegisterDateTime(LocalDateTime.now());
    map.put(member.getEmail(), member);
  }

  public void update(MemberC03B member) {
    map.put(member.getEmail(), member);
  }

  public Collection<MemberC03B> selectAll() {
    return map.values();
  }
}
