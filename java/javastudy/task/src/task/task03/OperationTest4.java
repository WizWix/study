package task.task03;

public class OperationTest4 {
  @SuppressWarnings({ "ConstantValue" })
  public static void main(String[] args) {
    final int x = 100;
    int y = 200;
    final boolean result = false;

    System.out.println("x < y && y >= 200 = " + (x < y && y >= 200));
    System.out.println("x < y && y < 200 = " + (x < y && y < 200));
    System.out.println("x > y && y++ > 200 = " + (x > y && y++ > 200));
    System.out.println("y = " + y--);
    System.out.println("x < y || y >= 200 = " + (x < y || y >= 200));
    System.out.println("x < y || y < 200 = " + (x < y || y < 200));
    System.out.println("x > y || y++ > 200 = " + (x > y || y++ > 200));
    System.out.println("y = " + ++y);
    System.out.println("x < y || y++ > 200 = " + (x < y || y++ > 200));
    System.out.println("y = " + y);
    System.out.println("!(x > y) = " + (x <= y));
  }
}
