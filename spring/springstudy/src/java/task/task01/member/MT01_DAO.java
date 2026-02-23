package task.task01.member;

import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class MT01_DAO {
  private static long nextId = 0;
  private final Map<String, MemberT01> map = new HashMap<>();

  public MemberT01 selectByEmail(String email) {
    return map.get(email);
  }

  public void insert(MemberT01 member) {
    if (member.getId() == 0) member.setId(nextId++);
    member.setRegisterDateTime(LocalDateTime.now());
    map.put(member.getEmail(), member);
  }

  public void update(MemberT01 member) {
    map.put(member.getEmail(), member);
  }

  public Collection<MemberT01> selectAll() {
    return map.values();
  }
}
