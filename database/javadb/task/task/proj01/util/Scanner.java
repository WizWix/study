package task.proj01.util;

import java.util.NoSuchElementException;

public final class Scanner {
  private static final java.util.Scanner sc = new java.util.Scanner(System.in);

  public static int getInt() {
    try {
      return Integer.parseInt(sc.nextLine().strip());
    } catch (NumberFormatException e) {
      return 0;
    }
  }

  public static long getLong() {
    try {
      return Long.parseLong(sc.nextLine().strip());
    } catch (NumberFormatException e) {
      return 0;
    }
  }

  public static String getStr() {
    try {
      return sc.nextLine().strip();
    } catch (NoSuchElementException e) {
      return "";
    }
  }

  public static double getDouble() {
    try {
      return Double.parseDouble(sc.nextLine().strip());
    } catch (NumberFormatException e) {
      return 0.0;
    }
  }
}
