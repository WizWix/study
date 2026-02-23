package study.ch03_oper.s02_operator;

import helper.util.Color;

import java.util.Scanner;

public class QuizEx {

  public static void main(String[] args) {
    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    byte b1 = 5;
    b1 = (byte) -b1; // (byte) casting is required
    final int result1 = 10 / b1;
    System.out.println(result1);

    System.out.println(Color.cyan + "#### Q2 ####" + Color.reset);
    int x1 = 10;
    int y1 = 20;
    final int z1 = (++x1) + (y1--);
    System.out.printf("x: %d, y: %d, z: %d%n", x1, y1, z1);

    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
    boolean stop1 = false;
    int c1 = 0;
    while (!stop1) if (c1 != 5) c1++;
    else
      // noinspection ConstantValue
      stop1 = !stop1;
    System.out.println(c1);

    System.out.println(Color.cyan + "#### Q4 ####" + Color.reset);
    final int pencils = 534;
    final int students = 30;
    final int pps = pencils / students;
    final int lft = pencils % students;
    System.out.printf("Pencils-per-student: %d, Leftover: %d%n", pps, lft);

    System.out.println(Color.cyan + "#### Q5 ####" + Color.reset);
    final int v1 = 5;
    final int v2 = 2;
    final double v3 = (double) v1 / v2; // (double) casting is required
    final int v4 = (int) (v3 * v2);
    System.out.printf("v3 = %f, v4 = %d%n", v3, v4);

    System.out.println(Color.cyan + "#### Q6 ####" + Color.reset);
    final int vx = 356;
    System.out.println(vx / 100 * 100);

    System.out.println(Color.cyan + "#### Q7 ####" + Color.reset);
    final float vf1 = 10F;
    final float vf2 = vf1 / 100;
    // noinspection ConstantValue
    if (vf2 == 0.1F) // 0.1F is required, instead of 0.1
      System.out.println("10%입니다");
    else System.out.println("10%가 아닙니다");

    System.out.println(Color.cyan + "#### Q8 ####" + Color.reset);
    final int lengthTop = 5;
    final int lengthBottom = 10;
    final int height = 7;
    final double area = (lengthTop + lengthBottom) * height / 2.0; // I can remove (double) cast via dividing 2.0 instead of 2 (auto-casting)
    System.out.println("Area: " + area);

    System.out.println(Color.cyan + "#### Q9 ####" + Color.reset);
    final Scanner sc = new Scanner(System.in);
    System.out.print("첫 번째 수 (피제수): ");
    final double d1 = sc.nextDouble();
    System.out.print("두 번째 수 (제수): ");
    final double d2 = sc.nextDouble();
    if (d2 == 0.0) System.out.println("결과: 무한대");
    else System.out.println("결과: " + d1 / d2);

    String x = sc.nextLine();

    System.out.println(Color.cyan + "#### Q10 ####" + Color.reset);
    final int va1 = 10;
    final int va2 = 3;
    final int va3 = 14;
    final double va4 = va1 * va1 * Double.parseDouble(va2 + "." + va3);
    System.out.println(va4);

    System.out.println(Color.cyan + "#### Q11 ####" + Color.reset);
    System.out.print("아이디: ");
    final String id = sc.nextLine();
    System.out.print("비밀번호: ");
    final int pw = sc.nextInt();

    if (id.equals("java")) {
      if (pw == 12345) System.out.println("로그인 성공");
      else System.out.println("로그인 실패: 비밀번호 미일치");
    } else System.out.println("로그인 실패: ID 부존재");

    // noinspection UnusedAssignment
    x = sc.nextLine();

    System.out.println(Color.cyan + "#### Q12 ####" + Color.reset);
    final int xx1 = 10;
    final int yy1 = 5;
    System.out.println("(x > 7) && (y <= 5) = " + (xx1 > 7 && yy1 <= 5));
    System.out.println("(x % 3 == 2) || (y % 2 != 1) = " + (xx1 % 3 == 2 || yy1 % 2 != 1));

    System.out.println(Color.cyan + "#### Q13 ####" + Color.reset);
    int vv1 = 0;
    vv1 += 20;
    vv1 -= 10;
    vv1 *= 10;
    vv1 /= 10;
    System.out.println(vv1);

    System.out.println(Color.cyan + "#### Q14 ####" + Color.reset);
    final int score = 85;
    // noinspection ConstantValue
    System.out.println((score <= 90) ? "가" : "나");

    sc.close();
  }
}
