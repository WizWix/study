package sb.sbs.study.jpa.member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {
  private final IMemberRepository repo;

  public Member createMember(Member member) {
    return repo.save(member);
  }

  public void deleteMember(Long id) {
    repo.deleteById(id);
  }

  public List<Member> getMembers() {
    return repo.findAll();
  }

  public Member updateMember(Member member) {
    Member updated = null;
    try {
      var existed = getMember(member.getId());
      if (!ObjectUtils.isEmpty(existed)) {
        updated = repo.save(member);
      }
    } catch (Exception e) {
      log.error("[Fail] e: {}", e.toString());
    }
    return updated;
  }

  public Optional<Member> getMember(Long id) {
    return repo.findById(id);
  }
}
