package helper.util;

import org.jetbrains.annotations.NotNull;

public final class Formatter {
  private Formatter() {
  }

  public static @NotNull String number(int n) {
    return String.format("%,d", n);
  }

  public static @NotNull String number(long n) {
    return String.format("%,d", n);
  }

  public static @NotNull String number(float n) {
    return String.format("%,f", n);
  }

  public static @NotNull String number(double n) {
    return String.format("%,f", n);
  }
}
