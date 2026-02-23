package study.ch08_db.member1;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class MemberC08A {
  private long id;
  private String email;
  private String password;
  private String name;
  private LocalDateTime registerDateTime;

  public MemberC08A(String email, String password, String name) {
    this.email = email;
    this.password = password;
    this.name = name;
  }

  public MemberC08A(String email, String password, String name, LocalDateTime registerDateTime) {
    this.email = email;
    this.password = password;
    this.name = name;
    this.registerDateTime = registerDateTime;
  }

  public MemberC08A(long id, String email, String password, String name, LocalDateTime registerDateTime) {
    this.id = id;
    this.email = email;
    this.password = password;
    this.name = name;
    this.registerDateTime = registerDateTime;
  }

  public void changePassword(String oldPassword, String newPassword) {
    if (!oldPassword.equals(password) || oldPassword.equals(newPassword)) return;
    this.password = newPassword;
  }
}
