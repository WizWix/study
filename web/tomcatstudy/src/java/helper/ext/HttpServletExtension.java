package helper.ext;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.util.Map;


@SuppressWarnings("BooleanMethodIsAlwaysInverted")
/// Extend `jakarta.servlet.http.HttpServlet*` with Lombok
public class HttpServletExtension {
  private static final Map<Integer, String> errorMap = Map.of(
    200, "OK",
    400, "Bad Request",
    404, "Not Found",
    405, "Method Not Allowed",
    500, "Internal Server Error"
  );

  private static boolean checkMethodOnly(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, String expectedMethod, String message) {
    try {
      if (!request.getMethod().equals(expectedMethod)) {
        setErrorMessage(response, HttpServletResponse.SC_METHOD_NOT_ALLOWED, message);
        return false;
      }
      return true;
    } catch (IOException ignored) {
    }
    return false;
  }

  /// Clear response buffer and return `text/plain` with HTTP response status code and additional message.<br>
  /// After running this, just do `return;`.
  public static void setErrorMessage(@NotNull HttpServletResponse response, int sc, Object @NotNull ... os) throws IOException {
    response.reset();
    response.setStatus(sc);
    response.setContentType("text/plain;charset=UTF-8");
    String err = "%s %s".formatted(sc, errorMap.getOrDefault(sc, "Error"));
    response.getWriter().println(err);
    for (Object o : os) response.getWriter().println(o);
    response.flushBuffer();
  }

  /// Mark current JSP/Servelt as GET only.
  /// ```
  /// if (!HttpServletExtension.acceptsGetOnly(request, response)) return;
  /// ```
  public static boolean acceptsGetOnly(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response) {
    return checkMethodOnly(request, response, "GET", "This page only accepts GET method.");
  }

  /// Mark current JSP/Servelt as POST only.
  /// ```
  /// if (!HttpServletExtension.acceptsGetOnly(request, response)) return;
  /// ```
  public static boolean acceptsPostOnly(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response) {
    return checkMethodOnly(request, response, "POST", "This page only accepts POST method.");
  }

  /// Get `Cookie` from `request`. If there is no such cookie, `null` will be returned.
  public static @Nullable Cookie getCookie(@NotNull HttpServletRequest request, @NotNull String cookieName) {
    var cookies = request.getCookies();
    if (cookies == null) return null;
    for (var c : cookies) if (c.getName().equals(cookieName)) return c;
    return null;
  }
}
