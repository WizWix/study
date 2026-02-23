package study.ch08_db.member1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import study.ch08_db.member1.printer.MC08A_Printer;

import javax.sql.DataSource;

@Configuration
@ComponentScan(
    basePackages = {"study.ch08_db.member1"},
    excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = "study.ch08_db.member1.\\..*DAO")
)
@EnableTransactionManagement
public class MC08A_AppContext {
//  @Bean
//  public DataSource MC08A_dataSource(@Qualifier("mysqlDataSource") DataSource dataSource) {
//    return dataSource;
//  }

  @Bean
  public MC08A_DAO MC08A_dao(@Qualifier("mysqlDataSource") DataSource mysqlDataSource) {
    return new MC08A_DAO(mysqlDataSource);
  }

  @Bean
  public MC08A_Printer MC08A_printer() {
    return new MC08A_Printer();
  }

  @Bean
  public PlatformTransactionManager MC08A_transactionManager(@Qualifier("mysqlDataSource") DataSource mysqlDataSource) {
    DataSourceTransactionManager tm = new DataSourceTransactionManager();
    tm.setDataSource(mysqlDataSource);
    return tm;
  }


}
