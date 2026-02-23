package task.task03;

import java.util.Scanner;

public class OperationTest2 {
  public static void main(String[] args) {
    final Scanner sc = new Scanner(System.in);
    final double d1 = sc.nextDouble();
    final double d2 = sc.nextDouble();

    System.out.println("total = " + (d1 + d2));
    System.out.println("avg = " + (d1 + d2) / 2);

    sc.close();
  }
}
