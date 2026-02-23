package study.ch07_inherit.s01_inherit;

public class ParenEx {
  public static void main(String[] args) {
    Child c = new Child();
    c.add();
    c.sub();
  }
}

class Parent {
  final int a = 10;

  void add() {
    System.out.println("parent method 'add()'");
  }
}

class Child extends Parent {
  final double b = 20.5;

  void sub() {
    System.out.println("child method 'sub()'");
    System.out.println("a = " + a);
    System.out.println("b = " + b);
  }

  @Override
  void add() {
    // super.add();
    System.out.println("child overridden method 'add()'");
  }
}