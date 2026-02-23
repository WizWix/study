package study.ch12_thread.s01_thread;

import java.awt.Toolkit;

public class BeepPrintEx3 {
  public static void main(String[] args) {
    // Second Thread (using anon Runnable)
    // noinspection Convert2Lambda
    Thread t = new Thread(new Runnable() {
      @Override
      public void run() {
        Toolkit tk = Toolkit.getDefaultToolkit();
        for (int i = 0 ; i < 5 ; i++) {
          System.out.println("[BEEP]");
          tk.beep();
          try { Thread.sleep(500); } catch (Exception ignored) {}
        }
      }
    });
    t.start();
    for (int i = 0 ; i < 5 ; i++) {
      System.out.println("DING!");
      try { Thread.sleep(500); } catch (Exception ignored) {}
    }
  }
}
