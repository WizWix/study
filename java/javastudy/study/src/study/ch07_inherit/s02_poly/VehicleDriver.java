package study.ch07_inherit.s02_poly;

// Driver

class Driver {
  void drive(Vehicle v) { v.run(); }
}

// Vehicle

class Vehicle {
  void run() { System.out.println("Vehicle Run"); }
}

class Bus extends Vehicle {
  @Override
  void run() { System.out.println("Bus Run"); }
}

class Taxi extends Vehicle {
  @Override
  void run() { System.out.println("Taxi Run"); }
}
