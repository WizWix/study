package study.ch02_var_type.s04_sysio;

import helper.util.Color;

import java.util.Scanner;

public class QuizEx {
  public static void main(String[] args) {
    // #### Q1 ####
    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    final String name = "김자바";
    final int age = 25;
    final String tel1 = "010", tel2 = "123", tel3 = "4567";

    System.out.println("이름: " + name);
    System.out.print("나이: " + age + "\n");
    System.out.printf("전화: %s-%s-%s%n", tel1, tel2, tel3);

    // #### Q2 ####
    System.out.println(Color.cyan + "#### Q2 ####" + Color.reset);
    final Scanner sc = new Scanner(System.in);
    System.out.print("첫 번째 수: ");
    final int n1 = Integer.parseInt(sc.nextLine());
    System.out.print("두 번째 수: ");
    final int n2 = Integer.parseInt(sc.nextLine());
    System.out.println("덧셈 결과: " + (n1 + n2));

    // #### Q3 ####
    // re-use previous Scanner
    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
    System.out.println("[필수 정보 입력]");
    System.out.print("1. 이름: ");
    final String pname = sc.nextLine().strip();
    int pnum;
    while (true) {
      System.out.print("2. 주민번호 앞 6자리: ");
      final String pnum_input = sc.nextLine();
      if (pnum_input.matches("\\d{6}")) {
        pnum = Integer.parseInt(pnum_input);
        break;
      }
    }
    System.out.print("3. 전화번호: ");
    final String ptel = sc.nextLine().strip();
    System.out.println("----------------");
    System.out.println("[입력된 내용]");
    System.out.printf("1. 이름: %s%n", pname);
    System.out.printf("2. 주민번호 앞 6자리: %s%n", pnum);
    System.out.printf("3. 전화번호: %s%n", ptel);

    // Close Scanner after using it
    sc.close();
  }
}
