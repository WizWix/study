package study.ch06_lifecycle.member1.printer;

import org.springframework.beans.factory.annotation.Autowired;
import study.ch06_lifecycle.member1.MemberC05A;

import java.time.format.DateTimeFormatter;

public class MC06A_Printer {
  private final DateTimeFormatter def = DateTimeFormatter.ofPattern("yyMMdd HH:mm:ss");
  @Autowired(required = false)
  private DateTimeFormatter fmtOpt;

  public void print(MemberC05A m) {
    var fmt = (fmtOpt != null) ? fmtOpt : def;
    String tmp = "Member[ID=%s][이메일=%s][비밀번호=%s][이름=%s][등록일=%s]";
    String r = String.format(tmp, m.getId(), m.getEmail(), m.getPassword(), m.getName(), m.getRegisterDateTime().format(fmt));
    System.out.println(r);
  }

  public void print(String s) {
    System.out.println(s);
  }
}
