package task.task01.member;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import task.task01.member.printer.MT01_InfoPrinter;
import task.task01.member.printer.MT01_ListPrinter;
import task.task01.member.printer.MT01_Printer;
import task.task01.member.printer.MT01_VersionPrinter;
import task.task01.member.service.MT01_ChangePasswordService;
import task.task01.member.service.MT01_RegisterService;

@Configuration
public class MT01_AppContext {
  @Bean
  public MT01_DAO mt01_memberDao() {
    return new MT01_DAO();
  }

  @Bean
  public MT01_Printer mt01_printer() {
    return new MT01_Printer();
  }

  @Bean
  public MT01_RegisterService mt01_memberRegSvc() {
    // Dependencies Inject?
    var svc = new MT01_RegisterService();
    svc.setMemberDao(mt01_memberDao());
    return svc;
  }

  @Bean
  public MT01_ChangePasswordService mt01_changePwdSvc() {
    // Dependencies Inject?
    var svc = new MT01_ChangePasswordService();
    svc.setMemberDao(mt01_memberDao());
    return svc;
  }

  @Bean
  public MT01_ListPrinter mt01_listPrinter() {
    // Dependencies Inject?
    var lp = new MT01_ListPrinter();
    lp.setPrinter(mt01_printer());
    return lp;
  }

  @Bean
  public MT01_InfoPrinter mt01_infoPrinter() {
    // Dependencies Inject?
    var ip = new MT01_InfoPrinter();
    ip.setDao(mt01_memberDao());
    ip.setPrinter(mt01_printer());
    return ip;
  }

  @Bean
  public MT01_VersionPrinter mt01_versionPrinter() {
    // Dependencies Inject?
    var vp = new MT01_VersionPrinter();
    vp.setMajor(1);
    vp.setMinor(0);
    return vp;
  }
}
