package study.ch05_comp_scan.member1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import study.ch05_comp_scan.member1.printer.MC05A_Printer;

@Configuration
@ComponentScan(
    basePackages = {"study.ch05_comp_scan.member1"},
    excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = "study.ch05_comp_scan.member1.\\..*DAO")
)
public class MC05A_AppContext {
  @Bean
  public MC05A_DAO MC05A_dao() {
    return new MC05A_DAO();
  }

  @Bean
  public MC05A_Printer MC05A_printer() {
    return new MC05A_Printer();
  }

  // These can be commented out because of '@Component' put to those classes
  /*
  @Bean
  public MC05A_RegisterService MC05A_memberRegSvc() {
    // Dependencies Inject?
    return new MC05A_RegisterService();
  }

  @Bean
  public MC05A_ChangePasswordService MC05A_changePwdSvc() {
    // Dependencies Inject?
    return new MC05A_ChangePasswordService();
  }

  @Bean
  public MC05A_ListPrinter MC05A_listPrinter() {
    // Dependencies Inject?
    return new MC05A_ListPrinter();
  }

  @Bean
  public MC05A_InfoPrinter MC05A_infoPrinter() {
    // Dependencies Inject?
    return new MC05A_InfoPrinter();
  }

  @Bean
  public MC05A_VersionPrinter MC05A_versionPrinter() {
    // Dependencies Inject?
    return new MC05A_VersionPrinter(1, 0);
  }
  */
}
