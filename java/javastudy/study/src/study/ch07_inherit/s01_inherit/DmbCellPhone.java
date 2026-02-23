package study.ch07_inherit.s01_inherit;

class CellPhone {
  final String model;
  final String color;

  public CellPhone(String model, String color) {
    this.model = model;
    this.color = color;
  }

  void powerOn() {
    System.out.println("Power On");
  }

  void powerOff() {
    System.out.println("Power Off");
  }

  void bell() {
    System.out.println("Ring Bell");
  }

  void sendVoice(String msg) {
    System.out.println("Self: " + msg);
  }

  void receiveVoice(String msg) {
    System.out.println("Oppo: " + msg);
  }

  void hangUp() {
    System.out.println("Hang Up");
  }
}

public class DmbCellPhone extends CellPhone {
  int channel;

  public DmbCellPhone(String model, String color, int channel) {
    super(model, color);
    this.channel = channel;
  }

  void turnOnDmb() {
    System.out.println("Receiving DMB from channel " + channel);
  }

  @SuppressWarnings("SameParameterValue")
  void changeChannelDmb(int channel) {
    this.channel = channel;
    System.out.println("Switching to channel " + channel);
  }

  void turnOffDmb() {
    System.out.println("Stop receiving DMB");
  }
}
