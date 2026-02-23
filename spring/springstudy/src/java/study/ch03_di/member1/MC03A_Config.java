package study.ch03_di.member1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MC03A_Config {
  @Bean
  public MC03A_DAO mc03a_dao() {
    return new MC03A_DAO();
  }
}
