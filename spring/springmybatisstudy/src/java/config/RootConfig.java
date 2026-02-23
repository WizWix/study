package config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.util.Locale;

@Configuration
public class RootConfig {
  @Bean
  public DataSource mysqlDataSource() {
    HikariConfig config = new HikariConfig();
    config.setDriverClassName("com.mysql.cj.jdbc.Driver");
    config.setJdbcUrl("jdbc:mysql://localhost:3306/madang?user=root");
    config.setUsername("root");
    config.setPassword("mysql");
    config.setMaximumPoolSize(5);
    config.setMinimumIdle(5);
    config.setPoolName("MySQLPool");
    return new HikariDataSource(config);
  }

  @Bean
  @Primary
  public DataSource oracleDataSource() {
    HikariConfig config = new HikariConfig();
    config.setDriverClassName("oracle.jdbc.driver.OracleDriver");
    config.setJdbcUrl("jdbc:oracle:thin:@localhost:1521:orcl");
    config.setUsername("javalink");
    config.setPassword("javalink");
    config.setMaximumPoolSize(5);
    config.setMinimumIdle(5);
    config.setPoolName("OraclePool");
    return new HikariDataSource(config);
  }

  @Bean
  public JdbcTemplate oracleJdbcTemplate(@Qualifier("oracleDataSource") DataSource dataSource) {
    return new JdbcTemplate(dataSource);
  }

  @Bean
  public MessageSource messageSource() {
    ResourceBundleMessageSource s = new ResourceBundleMessageSource();
    s.setBasenames("message/ch12", "message/ch13");
    s.setDefaultEncoding("UTF-8");
    s.setFallbackToSystemLocale(false);
    s.setDefaultLocale(Locale.US);
    s.setUseCodeAsDefaultMessage(true);
    return s;
  }
}
