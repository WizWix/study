package study.ch06_class.s01_oop;

public class ClassEx {
  // Static Fields
  public static int snum1;
  private static int snum2;

  // Static Initializer
  static {
    System.out.println("ClassEx static initializer");
  }

  private final int num2;
  // Instance Fields
  public int num1;

  // Instance Initializer
  {
    System.out.println("ClassEx instance initializer");
  }

  // Constructor
  public ClassEx() {
    this.num1 = 10;
    this.num2 = 20;
  }

  // Static Method
  public static int minus() {
    return snum1 - snum2;
  }

  public static void main(String[] args) {
    System.out.println("ClassEx main");
    ClassEx c1 = new ClassEx();
    ClassEx c2 = new ClassEx();
  }

  public static int cal_minus(int a, int b) {
    return a - b;
  }

  // Instance Method
  public int plus() {
    return num1 + num2;
  }

  public int cal_plus(int a, int b) {
    return a - b;
  }

  @Override
  public String toString() {
    return String.format("ClassEx[num1=%d][num2=%d][snum1=%d][snum2=%d]", this.num1, this.num2, ClassEx.snum1, ClassEx.snum2);
  }
}
