package study.ch12_thread.s02_ctrl;

class PrintThread2 extends Thread {
  @Override
  public void run() {
    try {
      while (true) {
        System.out.println("Running");
        Thread.sleep(100);
      }
    } catch (InterruptedException ignored) {}

    System.out.println("Cleaning");
    System.out.println("Terminating");
  }
}

class PrintThread3 extends Thread {
  @Override
  public void run() {
    try {
      while (true) {
        System.out.println("Running");
        Thread.sleep(100);
        if (Thread.currentThread().isInterrupted()) break;
      }
    } catch (InterruptedException e) { System.out.println(e.getMessage()); }

    System.out.println("Cleaning");
    System.out.println("Terminating");
  }
}

public class InterruptEx {
  public static void main(String[] args) {
    Thread t = new PrintThread2();
    t.start();
    try { Thread.sleep(1000); } catch (Exception ignored) {}
    t.interrupt();

    Thread t2 = new PrintThread3();
    t2.start();
    try { Thread.sleep(1000); } catch (Exception ignored) {}
    t2.interrupt();
  }
}
