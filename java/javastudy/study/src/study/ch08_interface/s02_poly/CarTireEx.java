package study.ch08_interface.s02_poly;

// Functional Interface: Interface with only one abstract method. May have static or default methods.
@FunctionalInterface
interface Tire {
  void roll();
}

class HanhookTire implements Tire {
  @Override
  public void roll() { System.out.println("Hanhook Tire Rolling"); }
}

class KumhoTire implements Tire {
  @Override
  public void roll() { System.out.println("Kumho Tire Rolling"); }
}

class Car {
  final Tire blTire = new KumhoTire();
  final Tire brTire = new KumhoTire();
  Tire flTire = new HanhookTire();
  Tire frTire = new HanhookTire();

  void run() {
    flTire.roll();
    frTire.roll();
    blTire.roll();
    brTire.roll();
  }
}

public class CarTireEx {
  public static void main(String[] args) {
    Car c = new Car();
    c.run();
    c.flTire = new KumhoTire();
    c.frTire = new KumhoTire();
    c.run();
  }
}
