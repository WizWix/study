package sb.sbs.study.jpa.member;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IMemberRepository extends JpaRepository<Member, Long> {
  // blank
}
