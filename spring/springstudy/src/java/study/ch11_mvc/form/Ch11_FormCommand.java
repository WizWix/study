package study.ch11_mvc.form;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Ch11_FormCommand {
  private boolean allowNoti;
  private String[] favoriteOsName;
  private String[] favoriteOsCode;
  private String jobCode;
  private String loginType;
}
