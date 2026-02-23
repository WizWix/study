package study.ch03_di.member2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import study.ch03_di.member2.service.MC03B_ChangePasswordService;
import study.ch03_di.member2.service.MC03B_RegisterService;

@Configuration
@Import(MC03B_AppContext1.class)
public class MC03B_AppContext2 {
  // @Autowired - This is discouraged for using to field
  private final MC03B_AppContext1 common;

  public MC03B_AppContext2(MC03B_AppContext1 common) {
    this.common = common;
  }

  @Bean
  public MC03B_RegisterService mc03b_memberRegSvc() {
    // Dependencies Inject?
    var svc = new MC03B_RegisterService();
    svc.setMemberDao(common.mc03b_dao());
    return svc;
  }

  @Bean
  public MC03B_ChangePasswordService mc03b_changePwdSvc() {
    // Dependencies Inject?
    var svc = new MC03B_ChangePasswordService();
    svc.setMemberDao(common.mc03b_dao());
    return svc;
  }
}
