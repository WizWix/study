package study.ch08_interface.s02_poly;

// Functional Interface: Interface with only one abstract method. May have static or default methods.
@FunctionalInterface
interface Vehicle {
  void run();
}

class Driver {
  public void drive(Vehicle v) {
    if (v instanceof Bus b) b.checkFare();
    v.run();
  }
}

class Bus implements Vehicle {
  @Override
  public void run() { System.out.println("Bus runs"); }

  public void checkFare() { System.out.println("Checking fare"); }
}

class Taxi implements Vehicle {
  @Override
  public void run() { System.out.println("Taxi runs"); }
}

public class VehicleEx {
  public static void main(String[] args) {
    Driver d = new Driver();
    Bus b = new Bus();
    Taxi t = new Taxi();
    d.drive(b);
    d.drive(t);

    System.out.println("--------------------");

    Vehicle v = new Bus();
    v.run();
    // noinspection CastCanBeRemovedNarrowingVariableType
    Bus b2 = (Bus) v;
    b2.run();
    b2.checkFare();
  }
}
