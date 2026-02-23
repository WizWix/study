package study.ch06_lifecycle.member1;

import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class MC06A_DAO {
  private static long nextId = 0;
  private final Map<String, MemberC05A> map = new HashMap<>();

  public MemberC05A selectByEmail(String email) {
    return map.get(email);
  }

  public void insert(MemberC05A member) {
    if (member.getId() == 0) member.setId(nextId++);
    member.setRegisterDateTime(LocalDateTime.now());
    map.put(member.getEmail(), member);
  }

  public void update(MemberC05A member) {
    map.put(member.getEmail(), member);
  }

  public Collection<MemberC05A> selectAll() {
    return map.values();
  }
}
