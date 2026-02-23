package study.ch07_inherit.s01_inherit;

// region Student

class People {
  final String name;
  final String ssn;

  public People(final String name, final String ssn) {
    this.name = name;
    this.ssn = ssn;
  }
}

class Student extends People {
  final int studentNo;

  public Student(final String name, final String ssn, final int studentNo) {
    super(name, ssn);
    this.studentNo = studentNo;
  }
}

// endregion Student

// region Computer

class Calculator {
  void areaCircle(double r) {
    System.out.printf("Calculator areaCircle: %s%n", 3.14 * r * r);
  }
}

class Computer extends Calculator {
  void areaCircle(double r) {
    System.out.printf("Computer areaCircle: %s%n", Math.PI * r * r);
  }
}

// endregion Computer

// region Airplane

class Airplane {
  public void land() {
    System.out.println("landing");
  }

  public void fly() {
    System.out.println("fly");
  }

  public void takeOff() {
    System.out.println("takeoff");
  }
}

class SupersonicAirplane extends Airplane {
  public static final int NORMAL = 1;
  public static final int SUPERSONIC = 2;
  public int flyMode = NORMAL;

  @Override
  public void fly() {
    if (flyMode == SUPERSONIC) System.out.println("supersonic fly");
    else super.fly();
  }
}

// endregion Airplane

// region Car

class Car {
  public int speed;

  public void speedUp() { speed++; }

  public final void stop() {
    System.out.println("car stop");
    speed = 0;
  }
}

class SportsCar extends Car {
  @Override
  public void speedUp() {
    speed += 10;
  }
}

// endregion Car

public class ChapEx {
  public static void main(String[] args) {
    Student s = new Student("홍길동", "123456789", 1);
    System.out.printf("Student[name=%s][ssn=%s][studentNo=%s]", s.name, s.ssn, s.studentNo);

    System.out.println("----------------");

    int r = 10;
    new Calculator().areaCircle(r);
    new Computer().areaCircle(r);

    System.out.println("----------------");

    SupersonicAirplane a = new SupersonicAirplane();
    a.takeOff();
    a.fly();
    a.flyMode = SupersonicAirplane.SUPERSONIC;
    a.fly();
    a.flyMode = SupersonicAirplane.NORMAL;
    a.fly();
    a.land();

    System.out.println("----------------");

    SportsCar c = new SportsCar();
    c.speedUp();
    System.out.println(c.speed);
  }
}
