package task.task03;

public class OperationTest6 {
  @SuppressWarnings({ "PointlessBooleanExpression" })
  public static void main(String[] args) {
    final int x = 8;
    final int y = 3;
    final int result = 0;
    final boolean bResult = false;

    System.out.println("x & y = " + (x & y));
    System.out.println("true & false = " + (true && false));
    System.out.println("x | y = " + (x | y));
    System.out.println("true | false = " + (true || false));
    System.out.println("x ^ y = " + (x ^ y));
    System.out.println("true ^ false = " + true);
  }
}
