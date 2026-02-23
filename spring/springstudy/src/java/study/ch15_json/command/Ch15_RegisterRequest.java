package study.ch15_json.command;

import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Setter
@Getter
public class Ch15_RegisterRequest {
  private String confirmPassword;
  private String email;
  private String name;
  private String password;

  public boolean isPasswordEqualToConfirmPassword() {
    return password.equals(confirmPassword);
  }

  @Override
  public String toString() {
    return "RegisterRequest[이메일=%s][비밀번호=%s][비밀번호확인=%s][이름=%s]".formatted(email, password, confirmPassword, name);
  }

  @Component("Ch15_RegisterRequestValidator")
  public static class RRValidator implements Validator {
    private final Pattern pattern = Pattern.compile("^[_A-Za-z0-9-+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");

//    public RRValidator() {
//      System.out.println("RRValidator#new(): " + this);
//    }

    @Override
    public boolean supports(@NonNull Class<?> clazz) {
      return Ch15_RegisterRequest.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(@NonNull Object target, @NonNull Errors errors) {
      //System.out.println("RRValidator#validate(): " + this);
      Ch15_RegisterRequest regReq = (Ch15_RegisterRequest) target;
      if (regReq.getEmail() == null || regReq.getEmail().trim().isEmpty()) errors.rejectValue("email", "required");
      else {
        Matcher matcher = pattern.matcher(regReq.getEmail());
        if (!matcher.matches()) errors.rejectValue("email", "bad");
      }
      ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", "required");
      ValidationUtils.rejectIfEmpty(errors, "password", "required");
      ValidationUtils.rejectIfEmpty(errors, "confirmPassword", "required");
      if (!regReq.getPassword().isEmpty() && !regReq.isPasswordEqualToConfirmPassword()) errors.rejectValue("confirmPassword", "nomatch");
    }
  }
}
