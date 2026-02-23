package task.task10;

import org.jetbrains.annotations.NotNull;

public class ExceptionTest1 {
  public static void main(String @NotNull [] args) {
    try {
      String a0 = (args.length > 0) ? args[0] : "0";
      int num = Integer.parseInt(a0);
      int result = 10 / num;
      System.out.println("Result = " + result);
    } catch (ArithmeticException e) {
      System.out.println("그러면 안 돼요. (0으로 나누기)");
    }
    System.out.println("계속 실행");
  }
}
