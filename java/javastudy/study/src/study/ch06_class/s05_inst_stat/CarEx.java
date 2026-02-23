package study.ch06_class.s05_inst_stat;

public class CarEx {
  public static void main(String[] args) {
    Car c = new Car("내 차");
    Car c2 = new Car("네 차");
    c.setSpeed(100);
    c2.setSpeed(90);

    c.run();
    c2.run();
  }
}

class Car {
  final String model;
  int speed;

  public Car(final String model) {
    this.model = model;
  }

  void setSpeed(int speed) {
    this.speed = speed;
  }

  void run() {
    for (int i = 0 ; i <= this.speed ; i += 10) {
      System.out.printf("%s이(가) 달립니다 (시속 %d km/h)%n", this.model, i);
    }
  }
}