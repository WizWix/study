package study.ch03_oper.s02_operator;

import helper.util.Color;

import java.util.Scanner;

@SuppressWarnings({ "ConstantValue" })
public class LogicOperEx {
  public static void main(String[] args) {
    int c;
    try (Scanner s = new Scanner(System.in)) {
      System.out.print("문자 입력: ");
      c = s.next().toCharArray()[0];
    }
    System.out.printf("입력한 문자: %c%n", c);
    if (c >= 'A' && c <= 'Z') // '&': 무조건 양쪽 모두 계산, '&&': 앞이 거짓일 경우 뒤는 계산 안함
      System.out.println("영어 대문자");
    else if (c >= 'a' && c <= 'z') System.out.println("영어 소문자");
    else if (c >= '0' && c <= '9') System.out.println("숫자");
    else System.out.println("기타");
    System.out.println(Color.cyan + "------------" + Color.reset);

    final int v = 6;
    if (v % 2 == 0 || v % 3 == 0) // '|': 무조건 양쪽 모두 계산, '||': 앞이 참일 경우 뒤는 계산 안함
      System.out.println("2 혹은 3의 배수");
    if (v % 2 == 0 || v % 3 == 0) System.out.println("2 혹은 3의 배수");
  }
}
