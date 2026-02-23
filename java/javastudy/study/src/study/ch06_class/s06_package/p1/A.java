package study.ch06_class.s06_package.p1;

public class A {
  private final int f3;
  public int f1;
  int f2;
  A a1 = new A(true);
  A a2 = new A(1);
  A a3 = new A("a");

  public A(boolean a) {
    this();
  }

  public A() {
    f1 = 1;
    f2 = 2;
    f3 = 3;

    m1();
    m2();
    m3();
  }

  public void m1() {}

  void m2() {}

  private void m3() {}

  A(int b) {
    this();
  }

  private A(String a) {
    this();
  }
}
