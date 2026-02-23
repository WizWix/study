package study.ch09_nested.s01_intro;

// outer class
// B, C, D are inner class
class A {
  A() { System.out.println("Instance A created"); }

  // member method
  void m() {
    // local class

    class D {
      int f1 = 4;

      D() { System.out.println("Instance D created"); }

      void m1() { System.out.println("D.m1() is called"); }
    }
    D d = new D();
    d.f1 = 10;
    d.m1();
  }

  // static member class
  static class C {
    // static field is only available in inner static member class
    static int f2 = 32;
    int f1 = 31;

    C() { System.out.println("Instance C created"); }

    // static method is only available in inner static member class
    static void m2() { System.out.println("C.m2() (static) is called"); }

    void m1() { System.out.println("C.m1() is called"); }
  }

  // instance member class
  @SuppressWarnings("InnerClassMayBeStatic")
  class B {
    int f1 = 2;

    B() { System.out.println("Instance B created"); }

    void m1() { System.out.println("B.m1() is called"); }
  }
}

public class NestEx {
  public static void main(String[] args) {
    // A
    A a = new A();
    // B: instance member class
    A.B b = a.new B(); // this looks weird to me :(
    b.f1 = 30;
    b.m1();

    // C: static member class
    A.C c = new A.C();
    c.f1 = 30;
    c.m1();
    A.C.f2 = 30;
    A.C.m2();

    // D: local class object
    a.m();

    System.out.println("================");
    main2();
  }

  private static void main2() {
    A a = new A();
    A.B b = a.new B();
    A.C c = new A.C();
    System.out.println("b.f1 = " + b.f1);
    System.out.println("A.C.f2 = " + A.C.f2); // A.C.f2 is already affected by 'main'
    System.out.println("c.f1 = " + c.f1);
    b.m1();
    c.m1();
    A.C.m2();
    a.m(); // D
  }
}
