package sb.sbs.study.security.samplewebsite;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ISecurityMemberRepository extends JpaRepository<SecurityMember, Long> {
  Optional<SecurityMember> findByUsername(String username);
}
