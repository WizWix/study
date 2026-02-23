package task.task08.e1;

interface Interface1 {
  int interVar = 10;

  void if1m();
}

interface Flyable {
  void fly();
}

interface In1 {
  int x = 10;

  void in1m();
}

interface In2 {
  int x = 20;

  void in1m();

  void in2m();
}

class ExtendsTest implements In1, In2 {

  @Override
  public void in1m() { System.out.println("in1m"); }

  @Override
  public void in2m() { System.out.println("in2m"); }
}

class Interface1Impl implements Interface1 {
  @Override
  public void if1m() { System.out.println("'if1m()' implementation in I1Impl"); }
}

abstract class Vehicle1 {
  public void move() { System.out.println("Move"); }
}

class Interface2Impl extends Vehicle1 implements Flyable {
  @Override
  public void fly() { System.out.println("Fly"); }
}

public class InterfaceEx {
  public static void main(String[] args) {
    Interface1 i1 = new Interface1Impl();
    // noinspection AccessStaticViaInstance
    System.out.println("I1Impl.interVar = " + i1.interVar);
    System.out.println("I1.interVar = " + Interface1.interVar);
    i1.if1m();

    System.out.println("--------------------");

    Interface2Impl i2 = new Interface2Impl();
    i2.fly();
    i2.move();

    System.out.println("--------------------");

    ExtendsTest e = new ExtendsTest();
    e.in1m();
    e.in2m();
    System.out.println("In1.x = " + In1.x);
    System.out.println("In2.x = " + In2.x);
  }
}
