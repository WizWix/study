package study.ch06_class.s06_package.car;

import lombok.Getter;
import study.ch06_class.s06_package.car.hankook.SnowTire;
import study.ch06_class.s06_package.car.hyundai.engine.Engine;
import study.ch06_class.s06_package.car.kumho.BigWidthTire;

public class Car {
  Engine engine = new Engine();
  SnowTire tire1 = new SnowTire();
  BigWidthTire tire2 = new BigWidthTire();
  study.ch06_class.s06_package.car.hankook.Tire tire3 = new study.ch06_class.s06_package.car.hankook.Tire();
  study.ch06_class.s06_package.car.kumho.Tire tire4 = new study.ch06_class.s06_package.car.kumho.Tire();

  @Getter
  private int speed;
  @Getter
  private boolean stop;

  public void setSpeed(final int speed) {
    this.speed = Math.max(speed, 0);
  }

  public void setStop(final boolean stop) {
    this.stop = stop;
    this.speed = 0;
  }
}
