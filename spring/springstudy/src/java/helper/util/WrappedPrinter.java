package helper.util;

import java.io.PrintStream;

public final class WrappedPrinter {
  public static final Object lock = new Object();
  private static final int MAX_LINE_LENGTH = 120;
  private static final PrintStream out = System.out;
  private static int currentLineLength = 0;

  private WrappedPrinter() {
  }

  public static void print(String s) {
    synchronized (lock) {
      if (currentLineLength + s.length() > MAX_LINE_LENGTH) {
        out.println();
        currentLineLength = 0;
      }
      out.print(s);
      currentLineLength += s.length();
    }
  }

  public static void println() {
    synchronized (lock) {
      out.println();
      currentLineLength = 0;
    }
  }
}
