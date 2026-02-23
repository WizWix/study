package study.ch12_thread.s01_thread;

import helper.util.Sleep;
import helper.util.WrappedPrinter;
import helper.ext.PrintStreamExtension;
import lombok.experimental.ExtensionMethod;

class DigitThread extends Thread {
  private final int millis;

  public DigitThread(int millis) { this.millis = millis; }

  @Override
  public void run() {
    for (int i = 0 ; i < 30 ; i++) {
      WrappedPrinter.print(i + 1 + " ");
      Sleep.sleep(millis);
    }
  }
}

class DigitRunnable implements Runnable {

  @Override
  public void run() {
    for (int i = 0 ; i < 30 ; i++) {
      WrappedPrinter.print((i + 1) * 100 + " ");
      Sleep.sleep(2);
    }
  }
}

class AlphabetThread extends Thread {
  private final int millis;

  public AlphabetThread(int millis) { this.millis = millis; }

  @Override
  public void run() {
    for (char a = 'A' ; a <= 'Z' ; a++) {
      WrappedPrinter.print(a + " ");
      Sleep.sleep(millis);
    }
  }
}

@ExtensionMethod(PrintStreamExtension.class)
public class DigitThreadEx {
  public static void main(String[] args) {
    DigitThread d1 = new DigitThread(10);
    d1.start();
    DigitThread d2 = new DigitThread(13);
    d2.start();
    Thread d3 = new Thread(new DigitRunnable());
    d3.start();
    AlphabetThread a = new AlphabetThread(17);
    a.start();

    try {
      d1.join();
      d2.join();
      d3.join();
      a.join();
    } catch (InterruptedException ignored) {}

    WrappedPrinter.println();
    System.out.printSep();
  }
}
