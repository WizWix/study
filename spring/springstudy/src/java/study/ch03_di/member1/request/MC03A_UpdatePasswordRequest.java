package study.ch03_di.member1.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MC03A_UpdatePasswordRequest {
  private String email;
  private String oldPassword;
  private String newPassword;
}
