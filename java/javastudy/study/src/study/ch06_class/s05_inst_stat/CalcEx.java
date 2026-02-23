package study.ch06_class.s05_inst_stat;

public class CalcEx {
  public static void main(String[] args) {
    double result = 10 * 10 * Calculator.PI;
    int result2 = Calculator.plus(10, 20);
    int result3 = Calculator.minus(10, 5);

    System.out.printf("%s %s %s%n", result, result2, result3);

    Calculator c = Calculator.getInstance();

    // noinspection AccessStaticViaInstance
    System.out.println(c.PI);

    System.out.println(Calculator.EARTH_AREA + " km^2");
  }
}

@SuppressWarnings("SameParameterValue")
class Calculator {
  static final double EARTH_RADIUS = 6400;
  static final double PI = Math.PI;
  static final double EARTH_AREA = 4 * PI * EARTH_RADIUS * EARTH_RADIUS;
  // Singleton
  private static final Calculator singleton = new Calculator();
  String color;

  private Calculator() {}

  static Calculator getInstance() {
    return singleton;
  }

  static int plus(int a, int b) {
    return a + b;
  }

  static int minus(int a, int b) {
    return a - b;
  }

  void setColor(String color) {
    this.color = color;
  }
}