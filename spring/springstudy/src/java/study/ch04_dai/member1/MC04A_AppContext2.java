package study.ch04_dai.member1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import study.ch04_dai.member1.service.MC04A_ChangePasswordService;
import study.ch04_dai.member1.service.MC04A_RegisterService;

@Configuration
public class MC04A_AppContext2 {
  @Bean
  public MC04A_RegisterService mc04a_memberRegSvc() {
    // Dependencies Inject?
    return new MC04A_RegisterService();
  }

  @Bean
  public MC04A_ChangePasswordService mc04a_changePwdSvc() {
    // Dependencies Inject?
    return new MC04A_ChangePasswordService();
  }
}
