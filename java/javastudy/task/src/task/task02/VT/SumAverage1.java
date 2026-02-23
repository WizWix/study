package task.task02.VT;

import java.util.Scanner;

public class SumAverage1 {
  public static void main(String[] args) {
    final Scanner sc = new Scanner(System.in);
    System.out.print("첫 번째 실수: ");
    final double n1 = Double.parseDouble(sc.nextLine());
    System.out.print("두 번째 실수: ");
    final double n2 = Double.parseDouble(sc.nextLine());

    System.out.printf("합: %.2f | 평균: %.2f", n1 + n2, (n1 + n2) / 2);
    sc.close();
  }
}
