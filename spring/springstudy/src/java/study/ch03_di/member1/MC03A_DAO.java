package study.ch03_di.member1;

import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class MC03A_DAO {
  private static long nextId = 0;
  private final Map<String, MemberC03A> map = new HashMap<>();

  public MemberC03A selectByEmail(String email) {
    return map.get(email);
  }

  public void insert(MemberC03A member) {
    if (member.getId() == 0) member.setId(nextId++);
    map.put(member.getEmail(), member);
  }

  public void update(MemberC03A member) {
    map.put(member.getEmail(), member);
  }

  public Collection<MemberC03A> selectAll() {
    return map.values();
  }
}
