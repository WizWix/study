package study.ch05_comp_scan.member1;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class MemberC05A {
  private long id;
  private String email;
  private String password;
  private String name;
  private LocalDateTime registerDateTime;

  public MemberC05A(String email, String password, String name) {
    this.email = email;
    this.password = password;
    this.name = name;
  }

  public void changePassword(String oldPassword, String newPassword) {
    if (!oldPassword.equals(password) || oldPassword.equals(newPassword)) return;
    this.password = newPassword;
  }
}
