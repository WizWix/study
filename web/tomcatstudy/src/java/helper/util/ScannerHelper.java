package helper.util;

import java.util.NoSuchElementException;
import java.util.Scanner;

public final class ScannerHelper {
  private static final Scanner sc = new Scanner(System.in);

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

  public static String getString() {
    try {
      return sc.nextLine().strip();
    } catch (NoSuchElementException e) {
      return "";
    }
  }

  public static float getFloat() {
    try {
      return Float.parseFloat(sc.nextLine().strip());
    } catch (NumberFormatException e) {
      return 0.0F;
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
