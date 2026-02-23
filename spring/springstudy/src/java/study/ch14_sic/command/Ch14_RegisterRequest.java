package study.ch14_sic.command;

import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NonNull;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Setter
@Getter
public class Ch14_RegisterRequest {
  private String confirmPassword;
  private String email;
  private String name;
  private String password;

  public boolean isPasswordEqualToConfirmPassword() {
    return password.equals(confirmPassword);
  }

  public static class RRValidator implements Validator {
    private final Pattern pattern = Pattern.compile("^[_A-Za-z0-9-+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");

//    public RRValidator() {
//      System.out.println("RRValidator#new(): " + this);
//    }

    @Override
    public boolean supports(@NonNull Class<?> clazz) {
      return Ch14_RegisterRequest.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(@NonNull Object target, @NonNull Errors errors) {
      //System.out.println("RRValidator#validate(): " + this);
      Ch14_RegisterRequest regReq = (Ch14_RegisterRequest) target;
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
