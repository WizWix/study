package study.ch08_interface.s02_poly;

// Functional Interface: Interface with only one abstract method. May have static or default methods.
@FunctionalInterface
interface InterfaceA {
  void mA();
}

// Functional Interface: Interface with only one abstract method. May have static or default methods.
@FunctionalInterface
interface InterfaceB {
  void mB();
}

interface InterfaceC extends InterfaceA, InterfaceB {
  void mC();
}

class ImplC implements InterfaceC {
  @Override
  public void mA() { System.out.println("ImplC-mA()"); }

  @Override
  public void mB() { System.out.println("ImplC-mB()"); }

  @Override
  public void mC() { System.out.println("ImplC-mC()"); }
}

public class MultiImplEx {
  @SuppressWarnings("UnnecessaryLocalVariable")
  public static void main(String[] args) {
    ImplC i = new ImplC();
    InterfaceA ia = i;
    ia.mA();
    System.out.println();
    InterfaceB ib = i;
    ib.mB();
    System.out.println();
    InterfaceC ic = i;
    ic.mA();
    ic.mB();
    ic.mC();
  }
}
