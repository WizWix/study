package study.ch03_di.member2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import study.ch03_di.member2.printer.MC03B_InfoPrinter;
import study.ch03_di.member2.printer.MC03B_ListPrinter;
import study.ch03_di.member2.printer.MC03B_VersionPrinter;

@Configuration
@Import(MC03B_AppContext1.class)
public class MC03B_AppContext3 {
  // @Autowired - This is discouraged for using to field
  private final MC03B_AppContext1 common;

  public MC03B_AppContext3(MC03B_AppContext1 common) {
    this.common = common;
  }

  @Bean
  public MC03B_ListPrinter mc03b_listPrinter() {
    // Dependencies Inject?
    var lp = new MC03B_ListPrinter();
    lp.setDao(common.mc03b_dao());
    lp.setPrinter(common.mc03b_printer());
    return lp;
  }

  @Bean
  public MC03B_InfoPrinter mc03b_infoPrinter() {
    // Dependencies Inject?
    var ip = new MC03B_InfoPrinter();
    ip.setDao(common.mc03b_dao());
    ip.setPrinter(common.mc03b_printer());
    return ip;
  }

  @Bean
  public MC03B_VersionPrinter mc03b_versionPrinter() {
    // Dependencies Inject?
    var vp = new MC03B_VersionPrinter();
    vp.setMajor(1);
    vp.setMinor(0);
    return vp;
  }
}
