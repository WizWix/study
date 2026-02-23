package study.ch09_nested.s01_intro;

class A2 {
  static C2 f4 = new C2();
  B2 f1 = new B2();
  C2 f2 = new C2();

  static void m2() {
    C2 v2 = new C2();
  }

  void m1() {
    B2 v1 = new B2();
    C2 v2 = new C2();
  }

  static class C2 {}

  @SuppressWarnings("InnerClassMayBeStatic")
  class B2 {}
}

class A3 {
  static int f2;
  int f1;

  static void m2() {}

  void m1() {}

  static class C {
    void m1() {
      // These are from A3, but only static
      f2 = 30;
      m2();
    }
  }

  class B3 {
    void m1() {
      // These are from A3
      f1 = 10;
      A3.this.m1(); // calling 'm1()' (basically 'B3.m1()') will result infinite loop
      f2 = 20;
      m2();
    }
  }
}

public class NestEx2 {
  public static void main(String[] args) {

  }

  // Before Java 7
  private void m1(final int arg) {
    final int v = 1;
    class Inner {
      public void m() {
        int r = arg + v;
      }
    }
  }

  // After Java 7
  // 'arg' is effectively 'final'
  private void m2(int arg) {
    final int v = 1;
    class Inner {
      public void m() {
        int r = arg + v;
        // arg = 10; // 변수 'arg'은(는) 내부 클래스 내에서 액세스되므로 final 또는 유사 final이어야 합니다
      }
    }
  }
}
