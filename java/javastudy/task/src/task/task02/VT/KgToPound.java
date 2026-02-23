package task.task02.VT;

import java.util.Scanner;

public class KgToPound {
  public static void main(String[] args) {
    final Scanner sc = new Scanner(System.in);
    System.out.print("kg: ");
    final double kg = sc.nextDouble();
    final double pound = kg * 2.2046226218;

    System.out.printf("lbs: %.3f (rev-cal: %.3f)", pound, kg / 0.453592);
    sc.close();
  }
}
