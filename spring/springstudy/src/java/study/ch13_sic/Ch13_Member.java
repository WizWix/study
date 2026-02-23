package study.ch13_sic;

import lombok.Getter;
import lombok.Setter;
import study.ch13_sic.exception.Ch13_WrongIdPasswordException;

import java.time.LocalDateTime;

@Getter
public class Ch13_Member {
  private final String email;
  private final String name;
  private final LocalDateTime registerDateTime;
  @Setter
  private Long id;
  private String password;

  public Ch13_Member(String email, String password, String name, LocalDateTime regDateTime) {
    this.email = email;
    this.password = password;
    this.name = name;
    this.registerDateTime = regDateTime;
  }

  public void changePassword(String oldPassword, String newPassword) {
    if (!password.equals(oldPassword)) throw new Ch13_WrongIdPasswordException();
    this.password = newPassword;
  }

  public boolean matchPassword(String password) {
    return this.password.equals(password);
  }
}
