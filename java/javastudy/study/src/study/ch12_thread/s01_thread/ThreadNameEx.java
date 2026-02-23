package study.ch12_thread.s01_thread;

class ThreadA extends Thread {
  public ThreadA() { setName("ThreadA"); }

  public void run() { for (int i = 0 ; i < 2 ; i++) System.out.println("Output of " + getName()); }
}

class ThreadB extends Thread {
  public void run() { for (int i = 0 ; i < 2 ; i++) System.out.println("Output of " + getName()); }
}

public class ThreadNameEx {
  public static void main(String[] args) {
    Thread mainT = Thread.currentThread();
    System.out.println("Program init thread name: " + mainT.getName());
    ThreadA tA = new ThreadA();
    System.out.println("Work thread name: " + tA.getName());
    tA.start();
    ThreadB tB = new ThreadB();
    System.out.println("Work thread name: " + tB.getName());
    tB.start();
  }
}
