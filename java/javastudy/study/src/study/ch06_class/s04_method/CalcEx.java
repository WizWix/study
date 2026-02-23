package study.ch06_class.s04_method;

public class CalcEx {
  public static void main(String[] args) {
    Calculator c = new Calculator();
    // ↓ power is not on
    System.out.println(c.plus(1, 1));
    c.powerOn();
    // ↓ power is on
    System.out.println(c.plus(1, 1));
    System.out.println(c.plus(10.0, 2185.51));
    System.out.println(Integer.MIN_VALUE);
    System.out.println(c.minus(0, Integer.MAX_VALUE));
    System.out.println(c.divide(1000.0, 11.1));
    System.out.println(c.areaRect(1011.0));
    System.out.println(c.areaRect(10.1, 200.22));
    c.powerOff();
    // ↓ power is not on
    System.out.println(c.areaRect(10, 200.0));
  }
}

class Calculator {
  private boolean power = false;

  public Calculator() {}

  public Integer plus(int a, int b) {
    if (!power) return null;
    else return a + b;
  }

  public Double plus(double a, double b) {
    if (!power) return null;
    else return a + b;
  }

  public Integer minus(int a, int b) {
    if (!power) return null;
    else return a - b;
  }

  public Double minus(double a, double b) {
    if (!power) return null;
    else return a - b;
  }

  public Double divide(int a, int b) {
    if (!power) return null;
    else return (double) a / b;
  }

  public Double divide(double a, double b) {
    if (!power) return null;
    else return a / b;
  }

  public Double areaRect(double width) {
    if (!power) return null;
    return width * width;
  }

  public Double areaRect(double width, double height) {
    if (!power) return null;
    return width * height;
  }

  public void powerOn() { this.power = true; }

  public void powerOff() { this.power = false; }
}
