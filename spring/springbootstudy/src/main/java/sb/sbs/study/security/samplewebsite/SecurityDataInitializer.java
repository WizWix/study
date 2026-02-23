package sb.sbs.study.security.samplewebsite;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class SecurityDataInitializer {
  private final ISecurityMemberRepository memberRepo;
  private final PasswordEncoder encoder;

  @Bean
  public ApplicationRunner initializeSecurityData() {
    return args -> {
      if (memberRepo.findByUsername("user1").isEmpty()) {
        memberRepo.save(SecurityMember.builder().username("user1").password(encoder.encode("1234")).roles(Set.of("ROLE_MEMBER")).build());
      }
      if (memberRepo.findByUsername("admin1").isEmpty()) {
        memberRepo.save(SecurityMember.builder().username("admin1").password(encoder.encode("1234")).roles(Set.of("ROLE_ADMIN")).build());
      }
    };
  }
}
