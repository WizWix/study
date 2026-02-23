package study.ch04_dai.member1.printer;

import org.springframework.beans.factory.annotation.Autowired;
import study.ch04_dai.member1.MemberC04A;

import java.time.format.DateTimeFormatter;

public class MC04A_Printer {
  private final DateTimeFormatter def = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
  @Autowired(required = false)
  private DateTimeFormatter fmtOpt;

  public void print(MemberC04A m) {
    var fmt = (fmtOpt != null) ? fmtOpt : def;
    String tmp = "Member[ID=%s][이메일=%s][비밀번호=%s][이름=%s][등록일=%s]";
    String r = String.format(tmp, m.getId(), m.getEmail(), m.getPassword(), m.getName(), m.getRegisterDateTime().format(fmt));
    System.out.println(r);
  }
}
