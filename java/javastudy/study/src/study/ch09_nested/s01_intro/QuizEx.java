package study.ch09_nested.s01_intro;

class Car {
  static class Engine {}

  @SuppressWarnings("InnerClassMayBeStatic")
  class Tire {}
}

public class QuizEx {
  public static void main(String[] args) {
    Car c = new Car();
    Car.Tire t = c.new Tire();
    Car.Engine e = new Car.Engine();
  }
}
