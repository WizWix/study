package study.ch02_var_type.s02_types;

public class VarScopeEx {
  public static void main(String[] args) {
    final int v1 = 15;
    int v2 = 0; // added line to make it runnable
    // noinspection ConstantValue
    if (v1 > 10) {
      v2 = v1 - 10;
      System.out.println("v2 = " + v2);
    }
    final int v3 = v1 + v2 + 5; // v2 is not available
    System.out.println("v3 = " + v3);
  }
}
