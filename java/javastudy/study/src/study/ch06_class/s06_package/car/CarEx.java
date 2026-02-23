package study.ch06_class.s06_package.car;

public class CarEx {
  public static void main(String[] args) {
    Car c = new Car();

    c.setSpeed(-100);
    System.out.println("현재 속력 " + c.getSpeed());
    c.setSpeed(100);
    System.out.println("현재 속력 " + c.getSpeed());
    if (!c.isStop()) c.setStop(true);
    System.out.println("현재 속력 " + c.getSpeed());
  }
}
