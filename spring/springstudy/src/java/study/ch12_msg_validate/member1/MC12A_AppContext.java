package study.ch12_msg_validate.member1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import study.ch12_msg_validate.member1.service.MC12A_RegisterService;

import javax.sql.DataSource;

@Configuration
@ComponentScan(
    basePackages = {"study.ch12_msg_validate.member1"},
    excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = "study.ch12_msg_validate.member1.\\..*DAO")
)
@EnableTransactionManagement
//@ImportResource("/WEB-INF/spring/application-context.xml")
public class MC12A_AppContext {
  // Define required parameter directly inside of 'AppContext' and leave Bean definition method as parameter-less
  private final DataSource mysqlDataSource;

  public MC12A_AppContext(@Qualifier("mysqlDataSource") DataSource mysqlDataSource) {
    this.mysqlDataSource = mysqlDataSource;
  }

  @Bean
  public MC12A_RegisterService MC12A_RegisterService() {
    return new MC12A_RegisterService(MC12A_dao());
  }

  @Bean
  public MC12A_DAO MC12A_dao() {
    return new MC12A_DAO(this.mysqlDataSource);
  }

  @Bean
  public PlatformTransactionManager MC12A_transactionManager() {
    DataSourceTransactionManager tm = new DataSourceTransactionManager();
    tm.setDataSource(this.mysqlDataSource);
    return tm;
  }
}
