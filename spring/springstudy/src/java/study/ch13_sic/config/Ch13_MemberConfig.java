package study.ch13_sic.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import study.ch13_sic.Ch13_MemberDao;
import study.ch13_sic.service.Ch13_AuthService;
import study.ch13_sic.service.Ch13_ChangePasswordService;
import study.ch13_sic.service.Ch13_MemberRegisterService;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
public class Ch13_MemberConfig {
  @Bean("Ch13_AuthService")
  public Ch13_AuthService ch13_AuthService(@Qualifier("mysqlDataSource") DataSource datasource) {
    Ch13_AuthService authService = new Ch13_AuthService();
    authService.setMemberDao(ch13_MemberDao(datasource));
    return authService;
  }

  @Bean("Ch13_MemberDao")
  public Ch13_MemberDao ch13_MemberDao(@Qualifier("mysqlDataSource") DataSource datasource) {
    return new Ch13_MemberDao(datasource);
  }

  @Bean("Ch13_ChangePasswordService")
  public Ch13_ChangePasswordService ch13_ChangePasswordService(@Qualifier("mysqlDataSource") DataSource datasource) {
    Ch13_ChangePasswordService pwdSvc = new Ch13_ChangePasswordService();
    pwdSvc.setMemberDao(ch13_MemberDao(datasource));
    return pwdSvc;
  }

  @Bean("Ch13_MemberRegisterService")
  public Ch13_MemberRegisterService ch13_MemberRegisterService(@Qualifier("mysqlDataSource") DataSource datasource) {
    return new Ch13_MemberRegisterService(ch13_MemberDao(datasource));
  }

  @Bean("Ch13_PlatformTransactionManager")
  public PlatformTransactionManager ch13_PlatformTransactionManager(@Qualifier("mysqlDataSource") DataSource datasource) {
    DataSourceTransactionManager tm = new DataSourceTransactionManager();
    tm.setDataSource(datasource);
    return tm;
  }
}
