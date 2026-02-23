package study.ch06_lifecycle.member1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import study.ch06_lifecycle.member1.printer.MC06A_Printer;

@Configuration
@ComponentScan(
    basePackages = {"study.ch06_lifecycle.member1"},
    excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = "study.ch06_lifecycle.member1.\\..*DAO")
)
public class MC06A_AppContext {
  @Bean
  public MC06A_DAO MC06A_dao() {
    return new MC06A_DAO();
  }

  @Bean
  public MC06A_Printer MC06A_printer() {
    return new MC06A_Printer();
  }

  // These can be commented out because of '@Component' put to those classes
  /*
  @Bean
  public MC06A_RegisterService MC06A_memberRegSvc() {
    // Dependencies Inject?
    return new MC06A_RegisterService();
  }

  @Bean
  public MC06A_ChangePasswordService MC06A_changePwdSvc() {
    // Dependencies Inject?
    return new MC06A_ChangePasswordService();
  }

  @Bean
  public MC06A_ListPrinter MC06A_listPrinter() {
    // Dependencies Inject?
    return new MC06A_ListPrinter();
  }

  @Bean
  public MC06A_InfoPrinter MC06A_infoPrinter() {
    // Dependencies Inject?
    return new MC06A_InfoPrinter();
  }

  @Bean
  public MC06A_VersionPrinter MC06A_versionPrinter() {
    // Dependencies Inject?
    return new MC06A_VersionPrinter(1, 0);
  }
  */
}
