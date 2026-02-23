package study.ch07_inherit.s01_inherit;

public class PhoneEx {
  public static void main(String[] args) {
    DmbCellPhone dcp = new DmbCellPhone("jPhone", "Black", 100);

    System.out.printf("Model: %s, Color: %s, Channel: %s", dcp.model, dcp.color, dcp.channel);

    dcp.powerOn();
    dcp.bell();
    dcp.sendVoice("Hello, world");
    dcp.receiveVoice("Hello, again");
    dcp.sendVoice("Goodbye, world");
    dcp.hangUp();

    dcp.turnOnDmb();
    dcp.changeChannelDmb(120);
    dcp.turnOffDmb();
  }
}
