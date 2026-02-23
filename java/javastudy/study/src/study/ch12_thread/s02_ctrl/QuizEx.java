package study.ch12_thread.s02_ctrl;

import helper.ext.PrintStreamExtension;
import lombok.experimental.ExtensionMethod;

class MovieThread extends Thread {
  @Override
  @SuppressWarnings("BusyWait")
  public void run() {
    while (true) {
      System.out.println("Playing Video (MT)");
      if (Thread.currentThread().isInterrupted()) break;
      try { Thread.sleep(500); } catch (InterruptedException e) { System.out.println(e.getMessage()); }
    }
  }
}

class MovieThread2 extends Thread {
  @Override
  @SuppressWarnings("BusyWait")
  public void run() {
    while (true) {
      System.out.println("Playing Video (MT2)");
      try { Thread.sleep(500); } catch (InterruptedException e) { System.out.println(e.getMessage()); }
    }
  }
}

@ExtensionMethod(PrintStreamExtension.class)
public class QuizEx {
  public static void main(String[] args) {
    Thread t = new MovieThread();
    t.start();
    try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    t.interrupt();
    t.interrupt();

    System.out.printSep();

    Thread t2 = new MovieThread2();
    t2.setDaemon(true);
    t2.start();
    try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
    System.out.println("Quit");
  }
}
