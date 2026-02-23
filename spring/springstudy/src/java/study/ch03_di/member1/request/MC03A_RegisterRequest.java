package study.ch03_di.member1.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MC03A_RegisterRequest {
  private String email;
  private String password;
  private String name;
}

