package task.task02.VT;

import java.util.Scanner;

public class SumAverage2 {
  public static void main(String[] args) {
    final Scanner sc = new Scanner(System.in);
    System.out.print("첫 번째 실수: ");
    final int n1 = (int) Double.parseDouble(sc.nextLine());
    System.out.print("두 번째 실수: ");
    final int n2 = (int) Double.parseDouble(sc.nextLine());

    System.out.printf("합: %.2f | 평균: %.2f", (double) n1 + n2, ((double) (n1 + n2) / 2));
    sc.close();
  }
}
