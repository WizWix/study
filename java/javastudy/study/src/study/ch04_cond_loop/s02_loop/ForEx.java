package study.ch04_cond_loop.s02_loop;

import helper.util.Color;

public class ForEx {
  public static void main(String[] args) {
    for (int i = 1 ; i <= 10 ; i++) System.out.print(i + " ");
    System.out.println();
    System.out.println("------------");
    int sum = 0;
    for (int i = 1 ; i <= 100 ; i++) sum += i;
    System.out.println(sum);
    System.out.println("------------");
    sum = 0;
    int i;
    for (i = 1; i <= 100 ; i++) sum += i;
    System.out.println("i ~ " + (i - 1) + " = " + sum);
    System.out.println("------------");
    for (float f = 0.1F ; f <= 1.0F ; f += 0.1F) System.out.print(f + " ");
    System.out.println();
    System.out.println("------------");
    for (int m = 2 ; m <= 9 ; m++) {
      System.out.println("*** " + m + "단 ***");
      for (int n = 1 ; n <= 9 ; n++)
        System.out.print(m + " x " + n + " = " + Color.blue + (m * n) + Color.reset + "\t");
      System.out.println();
    }
    System.out.println("------------");
    for (int r = 0 ; r < 3 ; r++) {
      for (int c = 0 ; c < 5 ; c++) {
        System.out.print("(" + r + ", " + c + ") ");
        if (r == 1 && c == 2) break;
      }
      System.out.println();
    }
  }
}
