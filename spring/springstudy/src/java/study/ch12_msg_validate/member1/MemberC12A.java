package study.ch12_msg_validate.member1;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class MemberC12A {
  private String email;
  private long id;
  private String name;
  private String password;
  private LocalDateTime registerDateTime;

  public MemberC12A(String email, String password, String name) {
    this.email = email;
    this.password = password;
    this.name = name;
  }

  public MemberC12A(String email, String password, String name, LocalDateTime registerDateTime) {
    this.email = email;
    this.password = password;
    this.name = name;
    this.registerDateTime = registerDateTime;
  }

  public MemberC12A(long id, String email, String password, String name, LocalDateTime registerDateTime) {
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
