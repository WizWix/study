package study.ch06_class.s06_package.p2;

import study.ch06_class.s06_package.p1.A;
import study.ch06_class.s06_package.p1.B;

public class C {
  //  A a; // default
  B b;

  A a1 = new A(true);
  //  A a2 = new A(1);
  //  A a3 = new A("a");

  public C() {
    A a = new A();

    a.f1 = 100;
    //    a.f2 = 200; // default
    //    a.f3 = 300; // private

    a.m1();
    //    a.m2(); // default
    //    a.m3(); // private
  }
}
