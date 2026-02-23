package study.ch03_oper.s02_operator;

public class ArithmeticOperEx {
  public static void main(String[] args) {
    final int v1 = 5;
    final int v2 = 2;
    final int result1 = v1 + v2;
    System.out.println("result1 = " + result1);
    final int result2 = v1 - v2;
    System.out.println("result2 = " + result2);
    final int result3 = v1 * v2;
    System.out.println("result3 = " + result3);
    final int result4 = v1 / v2;
    System.out.println("result4 = " + result4);
    final int result5 = v1 % v2;
    System.out.println("result5 = " + result5);
    final double result6 = (double) v1 / v2;
    System.out.println("result6 = " + result6);
  }
}
