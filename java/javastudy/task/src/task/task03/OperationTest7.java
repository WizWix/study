package task.task03;

public class OperationTest7 {
  public static void main(String[] args) {
    int x = 3;
    int result = x << 2;
    System.out.println("x << 2 = " + result);
    x = -1;
    result = x >> 1;
    System.out.println("x >> 1 = " + result);
    result = x >>> 1;
    System.out.println("x >>> 1 = " + result);
  }
}
