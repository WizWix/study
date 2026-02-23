package study.ch12_thread.s01_thread;

class MovieThread extends Thread {
  @Override
  public void run() {
    for (int i = 0 ; i < 3 ; i++) {
      System.out.println("Playing Video");
      try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }
  }
}

class MusicRunnable implements Runnable {
  @Override
  public void run() {
    for (int i = 0 ; i < 3 ; i++) {
      System.out.println("Playing Audio");
      try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }
  }
}

public class QuizEx {
  public static void main(String[] args) {
    Thread t1 = new MovieThread();
    t1.start();
    Thread t2 = new Thread(new MusicRunnable());
    t2.start();
  }
}
