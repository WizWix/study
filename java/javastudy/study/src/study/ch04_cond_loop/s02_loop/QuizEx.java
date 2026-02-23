package study.ch04_cond_loop.s02_loop;

import helper.util.Color;

import java.util.Scanner;

public class QuizEx {
  private static final Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    int s1 = 0;
    for (int i = 1 ; i <= 100 ; i++) if (i % 3 == 0) s1 += i;
    System.out.println(s1);

    System.out.println(Color.cyan + "#### Q2 ####" + Color.reset);
    int d1 = 0, d2 = 0;
    while (d1 + d2 != 5) {
      d1 = (int) (Math.random() * 6) + 1;
      d2 = (int) (Math.random() * 6) + 1;
      System.out.printf("(%d, %d) ", d1, d2);
    }
    System.out.println();

    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
    for (int x = 1 ; x <= 10 ; x++) {
      for (int y = 1 ; y <= 10 ; y++) {
        // Possible solution: (x, y) = (5, 8), (10, 4)
        if (4 * x + 5 * y == 60) System.out.printf("4*%d + 5*%d = 60%n", x, y);
      }
    }

    System.out.println(Color.cyan + "#### Q4 ####" + Color.reset);
    int rn1 = 4;
    for (int i = 1 ; i <= rn1 ; i++) {
      for (int j = 1 ; j <= i ; j++)
        System.out.print("*");
      System.out.println();
    }

    System.out.println(Color.cyan + "#### Q5 ####" + Color.reset);
    int rn2 = 4;
    for (int i = 1 ; i <= rn2 ; i++) {
      for (int j = 1 ; j <= rn2 ; j++)
        if (i + j <= rn2) System.out.print(" ");
        else System.out.print("*");
      System.out.println();
    }

    System.out.println(Color.cyan + "#### Q6 ####" + Color.reset);
    boolean run = true;
    int balance = 0;
    while (run) {
      System.out.println("-----------------------------------");
      System.out.println("1. 예금 | 2. 출금 | 3. 잔고 | 4. 종료");
      System.out.println("-----------------------------------");
      System.out.print("선택> ");
      int input = getInt();
      switch (input) {
      case 1:
        System.out.print("예금액> ");
        balance += getInt();
        break;
      case 2:
        System.out.print("출금액> ");
        balance -= getInt();
        break;
      case 3:
        System.out.println("잔고> " + balance);
        break;
      case 4:
        System.out.println("프로그램 종료");
        run = false;
        break;
      }
    }
    sc.close();
  }

  private static int getInt() {
    try {
      return Integer.parseInt(sc.nextLine());
    } catch (NumberFormatException e) {
      return 0;
    }
  }
}
