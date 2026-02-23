package task.task06.e2;

class Good {
  static {
    System.out.println("Good Static Initialization Block");
  }

  {
    System.out.println("Good Instance Initialization Block");
  }
}

public class InitBlockEx {
  public static void main(String[] args) {
    Good g1 = new Good();
    Good g2 = new Good();
    Good g3 = new Good();
    System.out.println("main");
  }
}
