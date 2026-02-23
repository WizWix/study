package study.ch02_var_type.s04_sysio;

import java.io.IOException;

public class KeycodeEx {
  public static void main(String[] args) {
    while (true) try {
      final int k = System.in.read();
      if (k == 113) break;
      String c;
      switch (k) {
      case 8 -> c = "BACKSPACE";
      case 9 -> c = "TAB";
      case 10, 13 -> {
        continue;
      }
      case 16 -> c = "SHIFT";
      case 17 -> c = "CTRL";
      case 18 -> c = "ALT";
      case 27 -> c = "ESC";
      case 32 -> c = "SPACE";
      case 33 -> c = "PGUP";
      case 34 -> c = "PGDN";
      case 37 -> c = "←";
      case 38 -> c = "↑";
      case 39 -> c = "→";
      case 40 -> c = "↓";
      default -> c = String.valueOf((char) k);
      }
      System.out.printf("Keycode(%s): %s%n", c, k);
    } catch (final IOException e) {
      System.getLogger("KeycodeEx").log(System.Logger.Level.INFO, e);
    }
  }
}
