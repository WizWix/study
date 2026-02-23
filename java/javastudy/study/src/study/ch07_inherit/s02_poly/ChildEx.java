package study.ch07_inherit.s02_poly;

class Parent {
  public void meth1() {
    System.out.println("Parent().meth1()");
  }

  public void meth2() {
    System.out.println("Parent().meth2()");
  }
}

class Child extends Parent {
  @Override
  public void meth2() {
    System.out.println("Child().meth2()");
  }

  public void meth3() {
    System.out.println("Child().meth3()");
  }
}

public class ChildEx {
  public static void main(String[] args) {
    Child c = new Child();
    Parent p = c;
    p.meth1();
    p.meth2();
  }
}
