package helper.ext;

import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.PrintStream;

@SuppressWarnings("unused")
public class PrintStreamExtension {
  private static final char SEPARATOR_CHAR = '-';
  private static final int SEPARATOR_LENGTH = 40;

  public static void println(@NotNull PrintStream ps, Object @NotNull ... os) {
    print(ps, os);
    System.out.println();
  }

  public static void print(@NotNull PrintStream ps, Object @NotNull ... os) {
    try {
      for (Object o : os) ps.write((o + " ").getBytes());
    } catch (IOException e) {
      // noinspection CallToPrintStackTrace
      e.printStackTrace();
    }
  }

  public static void printfn(@NotNull PrintStream ps, String format, Object... args) {
    format = format + "%n";
    ps.printf(format, args);
  }

  public static void printSep(@NotNull PrintStream ps) {
    printSep(ps, SEPARATOR_CHAR, SEPARATOR_LENGTH);
  }

  public static void printSep(@NotNull PrintStream ps, char separator, int length) {
    printSep(ps, String.valueOf(separator), length);
  }

  public static void printSep(@NotNull PrintStream ps, String separator, int length) {
    if (separator == null || separator.isEmpty() || length <= 0) return;
    StringBuilder sb = new StringBuilder(length);
    while (sb.length() < length) sb.append(separator);
    ps.println(sb.substring(0, length));
  }

  public static void printSep(@NotNull PrintStream ps, int length) {
    printSep(ps, SEPARATOR_CHAR, length);
  }

  public static void printSep(@NotNull PrintStream ps, char separator) {
    printSep(ps, separator, SEPARATOR_LENGTH);
  }

  public static void printSep(@NotNull PrintStream ps, String separator) {
    printSep(ps, separator, SEPARATOR_LENGTH);
  }
}
