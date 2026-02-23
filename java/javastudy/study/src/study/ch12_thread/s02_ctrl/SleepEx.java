package study.ch12_thread.s02_ctrl;

import java.awt.Toolkit;

public class SleepEx {
  public static void main(String[] args) {
    Toolkit t = Toolkit.getDefaultToolkit();
    for (int i = 0 ; i < 5 ; i++) {
      System.out.println("[BEEP]");
      t.beep();
      try { Thread.sleep(3000); } catch (Exception ignored) {}
    }
  }
}
