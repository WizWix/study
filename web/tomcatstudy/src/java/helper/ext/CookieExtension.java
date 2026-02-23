package helper.ext;

import jakarta.servlet.http.Cookie;

public class CookieExtension {
  /// Return `true` if the given `Cookie` is present and has any valid value other than `null`.
  public static boolean isValid(Cookie c) {
    return c != null && StringExtension.isValid(c.getValue()) && !c.getValue().equals("null");
  }
}
