package study.ch09_nested.s02_anon;

// Functional Interface: Interface with only one abstract method. May have static or default methods.
@FunctionalInterface
interface Calculatable {
  int sum();
}

class Anon3 {
  private int f1;

  @SuppressWarnings("CommentedOutCode")
  public void m1(final int a1, int a2) {
    final int v1 = 0;
    int v2 = 0;
    f1 = 10;

    // a1 and a2 are effectively 'final'
    // a1 = 10; // final 변수 'a1'에 값을 대입할 수 없습니다

    Calculatable c = () -> f1 + a1 + a2 + v1 + v2;
    /*
    Calculatable c = new Calculatable() {
      @Override
      public int sum() { return f1 + a1 + a2 + v1 + v2; }
    };
     */
    System.out.println(c.sum());
  }
}

public class CalculatorEx {
  public static void main(String[] args) {
    Anon3 a = new Anon3();
    a.m1(0, 0);
  }
}
