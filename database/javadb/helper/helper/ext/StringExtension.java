package helper.ext;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

/** Extend <code>java.lang.String</code> with Lombok and Manifold */
public class StringExtension {
  /** @deprecated Use <code>formatted()</code> instead. */
  @Deprecated
  @NotNull
  @Contract(pure = true)
  public static String format(@NotNull String str, Object @NotNull ... os) { return String.format(str, os); }

  /** Print the String with <code>System.out.print()</code> */
  public static void print(@NotNull String str) { System.out.print(str); }

  /** Print the String with <code>System.out.println()</code> */
  public static void println(@NotNull String str) { System.out.println(str); }

  /** Return new String that is wrapped in 120 characters */
  public static String wrap(@NotNull String str) { return wrap(str, 120); }

  /** Return new String that is wrapped in <code>width</code> characters */
  public static String wrap(@NotNull String str, int width) {
    // noinspection ConstantValue
    if (str == null || str.isEmpty() || width <= 0) return str;
    StringBuilder sb = new StringBuilder();
    int length = str.length();

    for (int i = 0 ; i < length ; i += width) {
      int endIdx = Math.min(i + width, length);
      sb.append(str, i, endIdx);
      if (endIdx < length) sb.append(System.lineSeparator());
    }
    return sb.toString();
  }
}
