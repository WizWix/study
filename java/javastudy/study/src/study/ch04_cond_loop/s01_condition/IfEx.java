package study.ch04_cond_loop.s01_condition;

import helper.util.Color;

import java.util.Scanner;

public class IfEx {
  @SuppressWarnings("ConstantValue")
  public static void main(String[] args) {
    int score = 93;
    if (score >= 90) {
      System.out.println("점수 90 이상");
      System.out.println("A등급");
    } else {
      System.out.println("점수 90 미만");
      System.out.println("B등급");
    }

    System.out.println(Color.cyan + "------------" + Color.reset);

    var sc = new Scanner(System.in);

    System.out.print("Input character: ");
    char input = sc.next().charAt(0);
    switch (input) {
    case 'a':
    case 'A':
      System.out.println("Apple");
      break;
    case 'p', 'P':
      System.out.println("Pear");
      break;
    case 'g', 'G':
      System.out.println("Grape");
      break;
    default:
      System.out.println(input);
    }

    sc.close();
  }
}
