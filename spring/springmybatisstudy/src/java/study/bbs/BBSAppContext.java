package study.bbs;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import study.bbs.dao.ContentDao;

@Configuration
public class BBSAppContext {
  @Bean
  public ContentDao bbsContentDao(@Qualifier("oracleJdbcTemplate") JdbcTemplate template) {
    return new ContentDao(template);
  }
}
