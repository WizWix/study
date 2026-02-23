package study.ch07_inherit.s02_poly;

class Game {
  public void type() {
    System.out.println("Game().type()");
  }
}

class BaseBall extends Game {
  public void write() {
    System.out.println("BaseBall().write()");
  }

  @Override
  public void type() {
    super.type();
    System.out.println("BaseBall().type()");
  }
}

class Soccer extends Game {
  public void ball() {
    System.out.println("Soccer().ball()");
  }

  @Override
  public void type() {
    super.type();
    System.out.println("Soccer().type()");
  }
}

public class GameEx {
  public static void main(String[] args) {
    BaseBall b = new BaseBall();
    b.write();
    b.type();

    System.out.println("----------------");

    Game g = new BaseBall();
    g.type();
    //    g.write(); // there is no '.write()' under Game
    ((BaseBall) g).write();

    System.out.println("----------------");

    g = new Soccer();
    g.type();
    //    g.ball(); // there is no '.ball()' under Game
    ((Soccer) g).ball();

    System.out.println("----------------");

    g = new Game();
    g.type();
    try {
      // noinspection DataFlowIssue
      ((BaseBall) g).write();
    } catch (ClassCastException e) {
      // noinspection CallToPrintStackTrace
      e.printStackTrace();
    }

    System.out.println("----------------");

    Game g1 = new BaseBall();
    g1.type();
    BaseBall b1 = (BaseBall) g1;
    b1.type();
    Soccer s1 = (Soccer) g1;

  }
}
