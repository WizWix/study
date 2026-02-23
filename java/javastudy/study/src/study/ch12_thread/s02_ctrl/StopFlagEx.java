package study.ch12_thread.s02_ctrl;

import lombok.Setter;

class PrintThread1 extends Thread {
  @Setter
  private boolean stop;

  @Override
  public void run() {
    while (!stop) {
      System.out.println("Running");
      try { Thread.sleep(100); } catch (InterruptedException ignored) {}
    }
    System.out.println("Cleaning");
    System.out.println("Terminating");
  }
}

public class StopFlagEx {
  public static void main(String[] args) {
    PrintThread1 p = new PrintThread1();
    p.start();
    try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    p.setStop(true);
  }
}
