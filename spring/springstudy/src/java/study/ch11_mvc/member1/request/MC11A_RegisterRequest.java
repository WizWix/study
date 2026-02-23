package study.ch11_mvc.member1.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MC11A_RegisterRequest {
  private String email;
  private String name;
  private String password1;
  private String password2;

  public boolean isPasswordEquals() {
    return password1.equals(password2);
  }
}
