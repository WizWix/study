package study.ch06_class.s06_package.p1;

public class B {
  A a1 = new A(true);
  A a2 = new A(2);
  //  A a3 = new A("a"); // private

  public B() {
    A a = new A();
    a.f1 = 10;
    a.f2 = 20;
    //    a.f3 = 30; // private

    a.m1();
    a.m2();
    //    a.m3(); // private
  }
}
