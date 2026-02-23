package study.ch04_dai.member1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import study.ch04_dai.member1.printer.MC04A_Printer;

@Configuration
public class MC04A_AppContext1 {
  @Bean
  public MC04A_DAO mc04a_dao() {
    return new MC04A_DAO();
  }

  @Bean
  public MC04A_Printer mc04a_printer() {
    return new MC04A_Printer();
  }
}
