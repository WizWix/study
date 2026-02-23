package study.ch09_nested.s02_anon;

import org.jetbrains.annotations.NotNull;

// Functional Interface: Interface with only one abstract method. May have static or default methods.
@FunctionalInterface
interface Vehicle {
  void run();
}

// interface 'extends', not 'implements'
interface VehicleChild extends Vehicle {
  void run2();
}

class Worker {
  public void start() { System.out.println("Resting..."); }
}

class WorkerChild extends Worker {
  @Override
  public void start() { System.out.println("Doing nothing..."); }
}

class AnonQ1 {
  final Worker w = new Worker() {
    @Override
    public void start() { System.out.println("Designing..."); }
  };

  void m1() {
    Worker o = new Worker() {
      @Override
      public void start() { System.out.println("Develop..."); }
    };
    o.start();
  }

  void m2(@NotNull Worker r) { r.start(); }
}

class AnonQ2 {
  final Vehicle v = () -> System.out.println("Bycicle is running");

  void m1() {
    Vehicle v1 = () -> System.out.println("Car is running");
    v1.run();
  }

  void m2(@NotNull Vehicle v3) { v3.run(); }
}

class CheckBox {
  SelectListener l;

  void setOnSelectListener(SelectListener l) { this.l = l; }

  void select() { l.onSelect(); }

  // Functional Interface: Interface with only one abstract method. May have static or default methods.
  @SuppressWarnings("UnnecessaryModifier")
  @FunctionalInterface
  static interface SelectListener {
    void onSelect();
  }
}

public class QuizEx {
  public static void main(String[] args) {
    AnonQ1 a = new AnonQ1();
    a.w.start();

    a.m1();
    a.m2(new Worker() {
      @Override
      public void start() { System.out.println("Testing..."); }
    });

    a.m2(new WorkerChild()); // I'd rather use anon class than creating a class that would be used only once

    System.out.println("====================");

    AnonQ2 a2 = new AnonQ2();
    a2.v.run();
    a2.m1();
    a2.m2(() -> System.out.println("Truck is running")); // lambda is great

    System.out.println("====================");

    CheckBox c = new CheckBox();
    c.setOnSelectListener(() -> System.out.println("Changing background"));
    c.select();
  }
}
