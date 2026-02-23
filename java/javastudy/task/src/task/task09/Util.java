package task.task09;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Util {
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
