package study.ch14_sic.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import study.ch14_sic.Ch14_MemberDao;
import study.ch14_sic.service.Ch14_AuthService;
import study.ch14_sic.service.Ch14_ChangePasswordService;
import study.ch14_sic.service.Ch14_MemberRegisterService;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
public class Ch14_MemberConfig {
  @Bean("Ch14_AuthService")
  public Ch14_AuthService ch13_AuthService(@Qualifier("mysqlDataSource") DataSource datasource) {
    Ch14_AuthService authService = new Ch14_AuthService();
    authService.setMemberDao(ch13_MemberDao(datasource));
    return authService;
  }

  @Bean("Ch14_MemberDao")
  public Ch14_MemberDao ch13_MemberDao(@Qualifier("mysqlDataSource") DataSource datasource) {
    return new Ch14_MemberDao(datasource);
  }

  @Bean("Ch14_ChangePasswordService")
  public Ch14_ChangePasswordService ch13_ChangePasswordService(@Qualifier("mysqlDataSource") DataSource datasource) {
    Ch14_ChangePasswordService pwdSvc = new Ch14_ChangePasswordService();
    pwdSvc.setMemberDao(ch13_MemberDao(datasource));
    return pwdSvc;
  }

  @Bean("Ch14_MemberRegisterService")
  public Ch14_MemberRegisterService ch13_MemberRegisterService(@Qualifier("mysqlDataSource") DataSource datasource) {
    return new Ch14_MemberRegisterService(ch13_MemberDao(datasource));
  }

  @Bean("Ch14_PlatformTransactionManager")
  public PlatformTransactionManager ch13_PlatformTransactionManager(@Qualifier("mysqlDataSource") DataSource datasource) {
    DataSourceTransactionManager tm = new DataSourceTransactionManager();
    tm.setDataSource(datasource);
    return tm;
  }
}
