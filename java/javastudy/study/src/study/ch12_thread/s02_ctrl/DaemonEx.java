package study.ch12_thread.s02_ctrl;

class AutoSaveThread extends Thread {
  @Override
  public void run() {
    while (true) {
      try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
      save();
    }
  }

  public void save() { System.out.println("Saved"); }
}

public class DaemonEx {
  public static void main(String[] args) {
    AutoSaveThread t = new AutoSaveThread();
    t.setDaemon(true);
    t.start();

    try { Thread.sleep(3000); } catch (InterruptedException ignored) {}
    System.out.println("Quit");
  }
}
