package study.ch15_json.command;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NonNull;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

@Setter
@Getter
public class Ch15_ChangePasswordCommand {
  @JsonProperty("current_password")
  private String currentPassword;
  @JsonProperty("new_password")
  private String newPassword;

  public static class CPCValidator implements Validator {
    @Override
    public boolean supports(@NonNull Class<?> clazz) {
      return Ch15_ChangePasswordCommand.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(@NonNull Object target, @NonNull Errors errors) {
      ValidationUtils.rejectIfEmptyOrWhitespace(
          errors, "currentPassword", "required");
      ValidationUtils.rejectIfEmpty(errors, "newPassword", "required");
    }
  }
}
