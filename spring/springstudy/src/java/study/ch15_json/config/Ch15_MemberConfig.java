package study.ch15_json.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import study.ch15_json.Ch15_MemberDao;
import study.ch15_json.service.Ch15_AuthService;
import study.ch15_json.service.Ch15_ChangePasswordService;
import study.ch15_json.service.Ch15_MemberRegisterService;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
public class Ch15_MemberConfig {
  @Bean("Ch15_AuthService")
  public Ch15_AuthService ch13_AuthService(@Qualifier("mysqlDataSource") DataSource datasource) {
    Ch15_AuthService authService = new Ch15_AuthService();
    authService.setMemberDao(ch13_MemberDao(datasource));
    return authService;
  }

  @Bean("Ch15_MemberDao")
  public Ch15_MemberDao ch13_MemberDao(@Qualifier("mysqlDataSource") DataSource datasource) {
    return new Ch15_MemberDao(datasource);
  }

  @Bean("Ch15_ChangePasswordService")
  public Ch15_ChangePasswordService ch13_ChangePasswordService(@Qualifier("mysqlDataSource") DataSource datasource) {
    Ch15_ChangePasswordService pwdSvc = new Ch15_ChangePasswordService();
    pwdSvc.setMemberDao(ch13_MemberDao(datasource));
    return pwdSvc;
  }

  @Bean("Ch15_MemberRegisterService")
  public Ch15_MemberRegisterService ch13_MemberRegisterService(@Qualifier("mysqlDataSource") DataSource datasource) {
    return new Ch15_MemberRegisterService(ch13_MemberDao(datasource));
  }

  @Bean("Ch15_PlatformTransactionManager")
  public PlatformTransactionManager ch13_PlatformTransactionManager(@Qualifier("mysqlDataSource") DataSource datasource) {
    DataSourceTransactionManager tm = new DataSourceTransactionManager();
    tm.setDataSource(datasource);
    return tm;
  }
}
