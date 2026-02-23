package study.ch07_inherit.s02_poly;

class Car {
  int accRot;

  Tire fl = new Tire("FrontLeft", 6);
  Tire fr = new Tire("FrontRight", 2);
  Tire bl = new Tire("BackLeft", 3);
  Tire br = new Tire("BackRight", 4);

  // ex
  Tire t1 = new HanhookTire(null, 100);
  Tire t2 = new KumhoTire(null, 200);

  int run() {
    ++accRot;
    System.out.printf("[Car Run (%s)]%n", accRot);
    if (!fl.roll()) {
      stop();
      return 1;
    }
    if (!fr.roll()) {
      stop();
      return 2;
    }
    if (!bl.roll()) {
      stop();
      return 3;
    }
    if (!br.roll()) {
      stop();
      return 4;
    }
    return 0;
  }

  void stop() { System.out.println("[Car Stop]"); }
}

public class CarEx {
  public static void main(String[] args) {
    Car c = new Car();
    for (int i = 1 ; i <= 5 ; i++) {
      int probLoc = c.run();
      switch (probLoc) {
      case 1:
        System.out.println("FrontLeft Tire to Hankook Tire");
        c.fl = new HanhookTire("FrontLeft", 15);
        break;
      case 2:
        System.out.println("FrontRight Tire to Kumho Tire");
        c.fr = new KumhoTire("FrontRight", 13);
        break;
      case 3:
        System.out.println("BackLeft Tire to Hankook Tire");
        c.bl = new HanhookTire("BackLeft", 14);
        break;
      case 4:
        System.out.println("BackRight Tire to Kumho Tire");
        c.br = new KumhoTire("BackRight", 17);
        break;
      }
      System.out.println("------------");
    }
  }
}
