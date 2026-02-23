package study.ch04_cond_loop.s01_condition;

import helper.util.Color;

public class QuizEx {
  @SuppressWarnings({ "ConstantValue", "DataFlowIssue" })
  public static void main(String[] args) {
    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    int score = 85;
    System.out.print("등급은 ");
    if (score < 70) System.out.print("D");
    else if (score < 80) System.out.print("C");
    else if (score < 90) System.out.print("B");
    else System.out.print("A");

    System.out.println("입니다.");

    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    System.out.println("어떤 혜택?");
    char grade = 'C';
    switch (grade) {
    case 'A':
      System.out.println("VVIP");
    case 'B':
      System.out.println("VIP");
      break;
    case 'C':
      System.out.println("우수");
    case 'D':
      System.out.println("일반");
      break;
    default:
      System.out.println("혜택 없음");
    }
    System.out.println("감사");
  }
}
