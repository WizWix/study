package study.ch15_json;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import study.ch15_json.exception.Ch15_WrongIdPasswordException;

import java.time.LocalDateTime;

@Getter
public class Ch15_Member {
  private final String email;
  private final String name;
  @JsonFormat(pattern = "yyyy년 MM월 dd일 HH:mm:ss")
  @JsonProperty("register_datetime")
  private final LocalDateTime registerDateTime;
  @Setter
  private Long id;
  @JsonIgnore
  private String password;

  public Ch15_Member(String email, String password, String name, LocalDateTime regDateTime) {
    this.email = email;
    this.password = password;
    this.name = name;
    this.registerDateTime = regDateTime;
  }

  public void changePassword(String oldPassword, String newPassword) {
    if (!password.equals(oldPassword)) throw new Ch15_WrongIdPasswordException();
    this.password = newPassword;
  }

  public boolean matchPassword(String password) {
    return this.password.equals(password);
  }
}
