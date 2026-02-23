package study.ch04_dai.member1;

import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class MC04A_DAO {
  private static long nextId = 0;
  private final Map<String, MemberC04A> map = new HashMap<>();

  public MemberC04A selectByEmail(String email) {
    return map.get(email);
  }

  public void insert(MemberC04A member) {
    if (member.getId() == 0) member.setId(nextId++);
    member.setRegisterDateTime(LocalDateTime.now());
    map.put(member.getEmail(), member);
  }

  public void update(MemberC04A member) {
    map.put(member.getEmail(), member);
  }

  public Collection<MemberC04A> selectAll() {
    return map.values();
  }
}
