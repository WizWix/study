package study.ch06_class.s05_inst_stat;

public class FinalEx {
  public static void main(String[] args) {
    C c = new C();
    c.print();
  }
}

// if this class is 'final', it can't have subclass (no inheritance)

class A {
  static final int b = 100;
  int a = 10;

  public void print() {
    System.out.println("A");
  }
}

class B extends A {
  static final int b = 100; // 'final' only prevents value change in itself: It doesn't prevent overriding in subclass
  final int a = 11;

  // this method cannot be overridden
  @Override
  public final void print() {
    System.out.println("B.a: " + this.a);
    // noinspection AccessStaticViaInstance
    System.out.println("B.b: " + this.b);
  }
}

class C extends B {
  // print() won't see these variables
  // the only way of fixing it is overriding 'print()' in here, which is not possible because of 'final'
  static int b = 1000;
  int a = 100;
}
