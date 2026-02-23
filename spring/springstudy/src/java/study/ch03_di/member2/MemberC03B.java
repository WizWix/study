package study.ch03_di.member2;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
public class MemberC03B {
  private long id;
  private String email;
  private String password;
  private String name;
  private LocalDateTime registerDateTime;

  public MemberC03B(String email, String password, String name) {
    this.email = email;
    this.password = password;
    this.name = name;
  }

  @Override
  public String toString() {
    return "Member[ID=%s][이메일=%s][비밀번호=%s][이름=%s][등록일=%s]".formatted(id, email, password, name, registerDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
  }

  public void changePassword(String oldPassword, String newPassword) {
    if (!oldPassword.equals(password) || oldPassword.equals(newPassword)) return;
    this.password = newPassword;
  }
}
