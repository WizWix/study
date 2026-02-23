package study.ch12_thread.s01_thread;

import java.awt.Toolkit;

public class BeepPrintEx1 {
  public static void main(String[] args) {
    // Single Thread (main)
    Toolkit t = Toolkit.getDefaultToolkit();
    for (int i = 0 ; i < 5 ; i++) {
      System.out.println("[BEEP]");
      t.beep();
      try { Thread.sleep(500); } catch (Exception ignored) {}
    }
    for (int i = 0 ; i < 5 ; i++) {
      System.out.println("DING!");
      try { Thread.sleep(500); } catch (Exception ignored) {}
    }
  }
}
