package task.task06.e2;

class Boiler {
  int temp;

  void tempUp() {
    temp++;
  }

  @SuppressWarnings("SameParameterValue")
  void tempUp(int amount) {
    temp += amount;
  }

  @Override
  public String toString() {
    return String.format("Boiler[temp=%s]", this.temp);
  }
}

public class OverloadingTest {
  public static void main(String[] args) {
    Boiler b = new Boiler();
    System.out.println("현재 온도: " + b.temp);
    b.tempUp();
    System.out.println("현재 온도: " + b.temp);
    b.tempUp(20);
    System.out.println("현재 온도: " + b.temp);
  }
}
