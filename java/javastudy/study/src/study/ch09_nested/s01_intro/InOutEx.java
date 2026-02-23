package study.ch09_nested.s01_intro;

class Outter {
  final String f = "Outter Field";

  void m() {
    System.out.println("Outter Method");
  }

  class Inner {
    final String f = "Inner Field";

    void print() {
      System.out.println("'this.f' = " + this.f);
      this.m();
      System.out.println("'Outter.this.f' = " + Outter.this.f);
      Outter.this.m();
    }

    void m() {
      System.out.println("Inner Method");
    }
  }
}

public class InOutEx {
  public static void main(String[] args) {
    Outter o = new Outter();
    Outter.Inner i = o.new Inner();
    i.print();
  }
}
