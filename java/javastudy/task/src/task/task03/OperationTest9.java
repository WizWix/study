package task.task03;

import java.util.Scanner;

public class OperationTest9 {
  public static void main(String[] args) {
    int v;
    if (args.length >= 1) v = Integer.parseInt(args[0]);
    else try (Scanner s = new Scanner(System.in)) {
      System.out.print("수 입력: ");
      v = s.nextInt();
    }
    final String s = v % 2 == 0 ? "은(는) 짝수입니다." : "은(는) 홀수입니다.";
    System.out.println(v + s);
  }
}
