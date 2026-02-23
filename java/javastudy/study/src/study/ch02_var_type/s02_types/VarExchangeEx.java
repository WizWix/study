package study.ch02_var_type.s02_types;

public class VarExchangeEx {
  public static void main(String[] args) {
    // IJ will warn if 'x' and 'y' is used as variable name (this can be ignored,
    // though)
    int a = 3;
    int b = 5;
    System.out.println("a: " + a + ", b: " + b);
    final int temp = a;
    a = b;
    b = temp;
    System.out.println("a: " + a + ", b: " + b);
  }
}
