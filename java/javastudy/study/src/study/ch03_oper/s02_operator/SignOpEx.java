package study.ch03_oper.s02_operator;

public class SignOpEx {
  public static void main(String[] args) {
    final int x = -100;
    // noinspection UnaryPlus
    final int result1 = +x;
    final int result2 = -x;
    final byte b = 100;
    final byte result3 = (byte) -b;
    System.out.printf("x: %d, result1: %d, result2: %d, result3: %d%n", x, result1, result2, result3);
  }
}
