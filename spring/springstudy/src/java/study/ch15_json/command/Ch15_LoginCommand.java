package study.ch15_json.command;

import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NonNull;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

@Setter
@Getter
public class Ch15_LoginCommand {
  private String email;
  private String password;
  private boolean rememberEmail;

  public static class LCValidator implements Validator {
    @Override
    public boolean supports(@NonNull Class<?> clazz) {
      return Ch15_LoginCommand.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(@NonNull Object target, @NonNull Errors errors) {
      ValidationUtils.rejectIfEmptyOrWhitespace(errors, "email", "required");
      ValidationUtils.rejectIfEmpty(errors, "password", "required");
    }
  }
}
