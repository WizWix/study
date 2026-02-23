package study.ch11_mvc.member1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import study.ch11_mvc.member1.service.MC11A_RegisterService;

import javax.sql.DataSource;

@Configuration
@ComponentScan(
    basePackages = {"study.ch11_mvc.member1"},
    excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = "study.ch11_mvc.member1.\\..*DAO")
)
@EnableTransactionManagement
//@ImportResource("/WEB-INF/spring/application-context.xml")
public class MC11A_AppContext {
  // Define required parameter directly inside of 'AppContext' and leave Bean definition method as parameter-less
  private final DataSource mysqlDataSource;

  public MC11A_AppContext(@Qualifier("mysqlDataSource") DataSource mysqlDataSource) {
    this.mysqlDataSource = mysqlDataSource;
  }

  @Bean
  public MC11A_RegisterService MC11A_RegisterService() {
    return new MC11A_RegisterService(MC11A_dao());
  }

  @Bean
  public MC11A_DAO MC11A_dao() {
    return new MC11A_DAO(this.mysqlDataSource);
  }

  @Bean
  public PlatformTransactionManager MC11A_transactionManager() {
    DataSourceTransactionManager tm = new DataSourceTransactionManager();
    tm.setDataSource(this.mysqlDataSource);
    return tm;
  }
}
