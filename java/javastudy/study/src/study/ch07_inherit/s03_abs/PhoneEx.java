package study.ch07_inherit.s03_abs;

abstract class Phone {
  public final String owner;

  public Phone(String owner) { this.owner = owner; }

  public void turnOn() { System.out.println("Phone Turn On"); }

  public void turnOff() { System.out.println("Phone Turn Off"); }
}

class SmartPhone extends Phone {
  public SmartPhone(String owner) { super(owner); }

  public void netSearch() { System.out.println("Internet Search"); }
}

public class PhoneEx {
  public static void main(String[] args) {
    SmartPhone sp = new SmartPhone("홍");
    sp.turnOn();
    sp.netSearch();
    sp.turnOff();
  }
}
