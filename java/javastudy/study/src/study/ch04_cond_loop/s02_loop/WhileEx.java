package study.ch04_cond_loop.s02_loop;

import java.util.Scanner;

public class WhileEx {
  @SuppressWarnings("ConstantValue")
  public static void main(String[] args) {
    int i = 1;
    while (i <= 10) {
      System.out.print(i + " ");
      i++;
    }
    System.out.println();
    System.out.println("------------");
    int sum = 0;
    i = 1;
    while (i <= 100) {
      sum += i;
      i++;
    }
    System.out.println("1 ~ " + (i - 1) + ": " + sum);
    System.out.println("------------");
    while (true) {
      int num = (int) (Math.random() * 6) + 1;
      System.out.print(num + " ");
      if (num == 6) break;
    }
    System.out.println();
    System.out.println("------------");
    outter:
    for (char upper = 'A' ; upper <= 'Z' ; upper++) {
      for (char lower = 'a' ; lower <= 'z' ; lower++) {
        System.out.print(upper + "-" + lower + " ");
        if (lower == 'g') break outter;
      }
      System.out.println();
    }
    System.out.println();
    System.out.println("------------");
    for (int j = 1 ; j <= 10 ; j++) {
      if (j % 2 != 0) continue;
      System.out.print(j + " ");
    }
    System.out.println();
    System.out.println("------------");
    var sc = new Scanner(System.in);
    int rNum = (int) (Math.random() * 100);
    do {
      System.out.print("0~99 숫자 입력: ");
      int iNum = sc.nextInt();
      if (iNum < 0 || iNum > 99) continue; // filter out non 0~99 number
      if (iNum > rNum) System.out.println("너무 큼");
      else if (iNum < rNum) System.out.println("너무 작음");
      else {
        System.out.println("정답");
        break;
      }
    } while (true);
    sc.close();
  }
}
