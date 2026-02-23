package study.ch12_msg_validate.member1.request;

import helper.ext.StringExtension;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NonNull;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Getter
@Setter
public class MC12A_RegisterRequest {
  private String email;
  private String name;
  private String password1;
  private String password2;

  public boolean isPasswordEquals() {
    return password1.equals(password2);
  }

  public static class MC12A_RegisterRequestValidator implements Validator {
    @SuppressWarnings("FieldCanBeLocal")
    private final Pattern pat = Pattern.compile("^[_A-Za-z0-9-+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");

    @Override
    public boolean supports(@NonNull Class<?> clazz) {
      return MC12A_RegisterRequest.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(@NonNull Object target, @NonNull Errors errors) {
      MC12A_RegisterRequest req = (MC12A_RegisterRequest) target;
      if (req.getEmail() == null || req.getEmail().trim().isEmpty()) errors.rejectValue("email", "required");
      else {
        Matcher mat = pat.matcher(req.getEmail());
        if (!mat.matches()) errors.rejectValue("email", "malformed");
      }
      ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", "required");
      ValidationUtils.rejectIfEmpty(errors, "password1", "required");
      ValidationUtils.rejectIfEmpty(errors, "password2", "required");
      if (StringExtension.isValid(req.getPassword1()) && StringExtension.isValid(req.getPassword2())) {
        if (!req.getPassword1().equals(req.getPassword2())) errors.rejectValue("password2", "nomatch");
      }
    }
  }
}
