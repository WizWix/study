package study.ch06_class.s03_ctor;

import lombok.Setter;

public class CarEx {
  public static void main(String[] args) {
    Car c = new Car();
    System.out.println(c);

    System.out.println("--------------------");

    c.setSpeed(60);
    c.setColor("cyan");
    System.out.println(c);

    System.out.println("--------------------");

    Car c2 = new Car("자가용");
    Car c3 = new Car("커용", "빨강");
    Car c4 = new Car("택시", "검정", 200);

    System.out.println(c2);
    System.out.println(c3);
    System.out.println(c4);

    System.out.println("--------------------");

    c.setCompany("a");
    c2.setCompany("b");
    c3.setCompany("c");
    c4.setCompany("d");
    System.out.println(c);
    System.out.println(c2);
    System.out.println(c3);
    System.out.println(c4);
  }
}

@Setter
class Car {
  private String company = "Hyundai";
  private String model = "GRANDEUR";
  private String color = "black";
  private int maxSpeed = 350;
  private int speed;

  public Car() {}

  public Car(final String model, final String color, final int maxSpeed) {
    this(model, color);
    this.maxSpeed = maxSpeed;
  }

  public Car(final String model, final String color) {
    this(model);
    this.color = color;
  }

  public Car(final String model) {
    // this(); // If something is defined in 'Car()', it will also be executed
    // other than that, it is useless
    this.model = model;
  }

  public String toString() {
    return String.format("Car[company=%s][model=%s][color=%s][maxSpeed=%s][speed=%s]", this.company, this.model, this.color, this.maxSpeed,
                         this.speed);
  }
}