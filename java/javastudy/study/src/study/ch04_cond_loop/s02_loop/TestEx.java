package study.ch04_cond_loop.s02_loop;

@SuppressWarnings("SameParameterValue")
public class TestEx {
  public static void main(String[] args) {
    SubEx s = new SubEx();
    System.out.print(s.f1 + " | ");
    System.out.print(SubEx.f2 + " | ");
    System.out.print(s.sub(10, 2.5) + " | ");
    System.out.print(SubEx.add(52, 2.8) + " | ");
    System.out.println(sub(1, 2));
  }

  private static int sub(int a, double b) {
    return a - (int) b;
  }
}

// ----------------------------------------------------------------------------

@SuppressWarnings({ "SameParameterValue" })
class SubEx {
  static final float f2 = 8.5F;
  final float f1 = 12.2F;

  static int add(int a, double b) {
    return a + (int) b;
  }

  // unreachable method
  private void hello() {
    System.out.println("Hello!");
  }

  int sub(int a, double b) {
    return a - (int) b;
  }
}
