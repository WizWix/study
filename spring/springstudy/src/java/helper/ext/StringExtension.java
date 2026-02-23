package helper.ext;

import org.jetbrains.annotations.NotNull;

/// Extend `java.lang.String` with Lombok
@SuppressWarnings("BooleanMethodIsAlwaysInverted")
public class StringExtension {
  public static String escapeXml(@NotNull String str) {
    str = str.replaceAll("&", "&amp;");
    str = str.replaceAll("<", "&lt;");
    str = str.replaceAll(">", "&gt;");
    str = str.replaceAll("\"", "&quot;");
    str = str.replaceAll("'", "&#39;");
    return str;
  }

  /// Return `true` if given `String` is pure integer.
  public static boolean isInteger(String str) {
    if (str == null || str.isBlank()) return false;
    try {
      Integer.parseInt(str);
      return true;
    } catch (NumberFormatException ignored) {
      return false;
    }
  }

  /// Return `Integer` represented by the given `String` or default value
  public static int toInteger(String str, int defaultValue) {
    if (!isInteger(str)) return defaultValue;
    else return Integer.parseInt(str);
  }

  /// Return `true` if the `String` has any valid value
  public static boolean isValid(String str) {
    return str != null && !str.isBlank();
  }

  /// Print the String with `System.out.print()`
  public static void print(@NotNull String str) {
    System.out.print(str);
  }

  /// Print the String with `System.out.println()`
  public static void println(@NotNull String str) {
    System.out.println(str);
  }

  /// Return new String that is wrapped in 120 characters
  public static String wrap(@NotNull String str) {
    return wrap(str, 120);
  }

  /// Return new String that is wrapped in `width` characters
  public static String wrap(@NotNull String str, int width) {
    // noinspection ConstantValue
    if (str == null || str.isEmpty() || width <= 0) return str;
    StringBuilder sb = new StringBuilder();
    int length = str.length();

    for (int i = 0; i < length; i += width) {
      int endIdx = Math.min(i + width, length);
      sb.append(str, i, endIdx);
      if (endIdx < length) sb.append(System.lineSeparator());
    }
    return sb.toString();
  }
}
