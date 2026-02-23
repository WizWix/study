package task.task10;

import org.jetbrains.annotations.NotNull;

public class ExceptionTest4 {
  @SuppressWarnings("UnnecessaryReturnStatement")
  public static void main(String @NotNull [] args) {
    try {
      String a0 = (args.length > 0) ? args[0] : "2";
      int num = Integer.parseInt(a0);
      int result = 10 / num;
      System.out.println("Result = " + result);
    } catch (ArrayIndexOutOfBoundsException e) {
      System.out.println("인자가 없어요. (실행 인자 입력 필요)");
      return; // UnnecessaryReturnStatement
    } catch (NumberFormatException e) {
      System.out.println("그러면 안 돼요. (정수 해석 실패)");
      return; // UnnecessaryReturnStatement
    } catch (ArithmeticException e) {
      System.out.println("그러면 안 돼요. (0으로 나누기)");
      return; // UnnecessaryReturnStatement
    } finally {
      // this line will be executed even though 'catch' block 'return's.
      System.out.println("반드시 실행될 영역");
    }
  }
}
