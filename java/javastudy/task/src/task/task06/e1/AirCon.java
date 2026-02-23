package task.task06.e1;

public class AirCon {
  public String company;
  public String color;
  public int price;
  public int size;
  public int temp;

  boolean power = false;

  public void powerOn() {
    System.out.println("AirCon Power On");
    power = true;
  }

  public void powerOff() {
    System.out.println("AirCon Power Off");
    power = false;
  }

  void tempUp() {
    if (power) temp++;
    else System.out.println("ERROR: AirCon is off");
  }

  void tempDown() {
    if (power) temp--;
    else System.out.println("ERROR: AirCon is off");
  }
}
