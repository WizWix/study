package helper.ext;

import helper.util.Color;
import org.jetbrains.annotations.NotNull;

import java.io.PrintWriter;
import java.io.StringWriter;

public class ThrowableExtension {
  /** Print Stack Trace in STDOUT, with red color */
  public static void println(@NotNull Throwable t) {
    System.out.print(Color.red + getExceptionString(t) + Color.reset);
  }

  private static String getExceptionString(@NotNull Throwable t) {
    StringWriter sw = new StringWriter();
    try (PrintWriter pw = new PrintWriter(sw)) {
      t.printStackTrace(pw);
      pw.flush();
      return sw.toString();
      // returned String includes New Line character at the end of it
    }
  }
}
