package study.ch15_json.command;

import com.fasterxml.jackson.annotation.JsonProperty;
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
public class Ch15_ChangePasswordCommand2 {
  private String email;
  private String currentPassword;
  private String newPassword;

  @Override
  public String toString() {
    return "CPC2[email=%s][currentPassword=%s][newPassword=%s]".formatted(email, currentPassword, newPassword);
  }

  public static class CPCValidator implements Validator {
    private final Pattern pattern = Pattern.compile("^[_A-Za-z0-9-+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");

    @Override
    public boolean supports(@NonNull Class<?> clazz) {
      return Ch15_ChangePasswordCommand2.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(@NonNull Object target, @NonNull Errors errors) {
      var cpc2 = (Ch15_ChangePasswordCommand2) target;
      if (cpc2.email == null || cpc2.email.trim().isEmpty()) errors.rejectValue("email", "required");
      Matcher matcher = pattern.matcher(cpc2.email);
      if (!matcher.matches()) errors.rejectValue("email", "bad");
      ValidationUtils.rejectIfEmptyOrWhitespace(errors, "currentPassword", "required");
      ValidationUtils.rejectIfEmpty(errors, "newPassword", "required");
    }
  }
}
