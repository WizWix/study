package study.ch12_thread.s01_thread;

import lombok.Getter;

@Getter
class Calculator {
  private int mem;

  public void setMem(final int mem) {
    this.mem = mem;
    try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
    System.out.println(Thread.currentThread().getName() + ": " + this.mem);
  }
}

@Getter
class Calculator2 {
  private int mem;

  public synchronized void setMem(final int mem) {
    this.mem = mem;
    try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
    System.out.println(Thread.currentThread().getName() + ": " + this.mem);
  }
}

class User1 extends Thread {
  private Calculator c;

  public void setCalculator(Calculator c) {
    this.setName("User1");
    this.c = c;
  }

  @Override
  public void run() { c.setMem(100); }
}

class User1a extends Thread {
  private Calculator2 c;

  public void setCalculator(Calculator2 c) {
    this.setName("User1a");
    this.c = c;
  }

  @Override
  public void run() { c.setMem(100); }
}

class User2 extends Thread {
  private Calculator c;

  public void setCalculator(Calculator c) {
    this.setName("User2");
    this.c = c;
  }

  @Override
  public void run() { c.setMem(50); }
}

class User2a extends Thread {
  private Calculator2 c;

  public void setCalculator(Calculator2 c) {
    this.setName("User2a");
    this.c = c;
  }

  @Override
  public void run() { c.setMem(50); }
}

public class MainThreadEx {
  public static void main(String[] args) {
    // non-synchronized (thread-non-safe)
    Calculator c = new Calculator();
    User1 u1 = new User1();
    u1.setCalculator(c);
    u1.start();
    User2 u2 = new User2();
    u2.setCalculator(c);
    u2.start();

    // synchronized (thread-safe)
    Calculator2 d = new Calculator2();
    User1a u1a = new User1a();
    u1a.setCalculator(d);
    u1a.start();
    User2a u2a = new User2a();
    u2a.setCalculator(d);
    u2a.start();
  }
}
