package study.ch04_dai.member1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import study.ch04_dai.member1.printer.MC04A_InfoPrinter;
import study.ch04_dai.member1.printer.MC04A_ListPrinter;
import study.ch04_dai.member1.printer.MC04A_VersionPrinter;

@Configuration
public class MC04A_AppContext3 {
  @Bean
  public MC04A_ListPrinter mc04a_listPrinter() {
    // Dependencies Inject?
    return new MC04A_ListPrinter();
  }

  @Bean
  public MC04A_InfoPrinter mc04a_infoPrinter() {
    // Dependencies Inject?
    return new MC04A_InfoPrinter();
  }

  @Bean
  public MC04A_VersionPrinter mc04a_versionPrinter() {
    // Dependencies Inject?
    return new MC04A_VersionPrinter(1, 0);
  }
}
