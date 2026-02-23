package study.ch06_class.s04_method;

public class VargsEx {
  public static void main(String[] args) {
    test(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    test(10, 20);
    test(20, 30);
    System.out.println(test(10.0, 20.0));
    System.out.println(test(100.0, -20.0));
  }

  static void test(int... vargs) {
    for (int i : vargs) System.out.print(i + " ");
    System.out.println();
  }

  // method overloading
  static void test(int a, int b) {
    System.out.println(a + " " + b + " ");
  }

  static double test(double a, double b) {
    return a + b;
  }
}
