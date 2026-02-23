package task.task06.e1;

public class AirConUse {
  public static void main(String[] args) {
    AirCon ac = new AirCon();
    ac.color = "White";
    ac.temp = 10;
    ac.price = 10000;

    // ↓ Power off
    ac.tempUp();
    System.out.println("AirCon Temp: " + ac.temp);
    ac.powerOn();
    // ↓ Power on
    ac.powerOff();
    // ↓ Power off
    ac.tempDown();
    System.out.printf("temp=%d, color=%s, price=%d%n", ac.temp, ac.color, ac.price);

    System.out.println("--------------------");

    AirCon ac1 = new AirCon();
    ac1.color = "White";
    ac1.temp = 10;
    ac1.price = 10000;

    ac1.tempUp();
    System.out.printf("ac1 : temp=%d, color=%s, price=%d%n", ac1.temp, ac1.color, ac1.price);

    AirCon ac2 = new AirCon();
    System.out.printf("ac2 : temp=%d, color=%s, price=%d%n", ac2.temp, ac2.color, ac2.price);

    ac2 = ac1;
    System.out.printf("ac2 : temp=%d, color=%s, price=%d%n", ac2.temp, ac2.color, ac2.price);
  }
}
