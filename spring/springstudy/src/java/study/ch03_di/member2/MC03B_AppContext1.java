package study.ch03_di.member2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import study.ch03_di.member2.printer.MC03B_Printer;

@Configuration
public class MC03B_AppContext1 {
  @Bean
  public MC03B_DAO mc03b_dao() {
    return new MC03B_DAO();
  }

  @Bean
  public MC03B_Printer mc03b_printer() {
    return new MC03B_Printer();
  }
}
