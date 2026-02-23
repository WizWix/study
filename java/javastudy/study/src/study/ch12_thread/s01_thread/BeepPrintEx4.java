package study.ch12_thread.s01_thread;

import java.awt.Toolkit;

class BeepThread extends Thread {
  @Override
  public void run() {
    Toolkit tk = Toolkit.getDefaultToolkit();
    for (int i = 0 ; i < 5 ; i++) {
      System.out.println("[BEEP]");
      tk.beep();
      try { Thread.sleep(500); } catch (Exception ignored) {}
    }
  }
}

public class BeepPrintEx4 {
  public static void main(String[] args) {
    // Second Thread (using Thread)
    BeepThread t = new BeepThread();
    t.start();
    for (int i = 0 ; i < 5 ; i++) {
      System.out.println("DING!");
      try { Thread.sleep(500); } catch (Exception ignored) {}
    }
  }
}
