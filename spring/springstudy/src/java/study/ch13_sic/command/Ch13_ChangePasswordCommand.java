package study.ch13_sic.command;

import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NonNull;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

@Setter
@Getter
public class Ch13_ChangePasswordCommand {
  private String currentPassword;
  private String newPassword;

  public static class CPCValidator implements Validator {
    @Override
    public boolean supports(@NonNull Class<?> clazz) {
      return Ch13_ChangePasswordCommand.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(@NonNull Object target, @NonNull Errors errors) {
      ValidationUtils.rejectIfEmptyOrWhitespace(
          errors, "currentPassword", "required");
      ValidationUtils.rejectIfEmpty(errors, "newPassword", "required");
    }
  }
}
