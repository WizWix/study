package study.ch12_thread.s01_thread;

import java.awt.Toolkit;

class BeepTask implements Runnable {
  @Override
  public void run() {
    Toolkit t = Toolkit.getDefaultToolkit();
    for (int i = 0 ; i < 5 ; i++) {
      System.out.println("[BEEP]");
      t.beep();
      try { Thread.sleep(500); } catch (Exception ignored) {}
    }
  }
}

public class BeepPrintEx2 {
  public static void main(String[] args) {
    // Second Thread (using Runnable)
    Thread t = new Thread(new BeepTask());
    t.start();
    for (int i = 0 ; i < 5 ; i++) {
      System.out.println("DING!");
      try { Thread.sleep(500); } catch (Exception ignored) {}
    }
    /* ************************************************************* */

  }
}
