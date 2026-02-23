package study.ch05_ref.s02_arr;

import helper.util.Color;
import helper.util.Range;

import java.util.Scanner;

public class QuizEx {
  private static final Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    int[][] arr1 = { { 95, 86 }, { 83, 92, 96 }, { 78, 83, 93, 87, 88 } };
    System.out.printf("array.length = %d, array[2].length = %d%n", arr1.length, arr1[2].length);

    System.out.println(Color.cyan + "#### Q2 ####" + Color.reset);
    int max1 = 0;
    int[] arr2 = { 1, 5, 3, 8, 2 };
    for (int i : arr2) if (i > max1) max1 = i;
    System.out.println("max: " + max1);

    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
    // reuse arr1
    int sum1 = 0;
    double avg1;
    int lens = 0;
    for (int i : new Range(arr1.length)) {
      lens += arr1[i].length;
      for (int j : new Range(arr1[i].length)) {
        sum1 += arr1[i][j];
      }
    }
    avg1 = (double) sum1 / lens;
    System.out.printf("sum: %d, avg: %f", sum1, avg1);
    System.out.println();

    System.out.println(Color.cyan + "#### Q4 ####" + Color.reset);
    boolean run = true;
    int studentNum = 0;
    int[] scores = null;

    while (run) {
      System.out.println("---------------------------------------------------------");
      System.out.println("1. 학생수 | 2. 점수 입력 | 3. 점수 리스트 | 4. 분석 | 5. 종료");
      System.out.println("---------------------------------------------------------");
      System.out.print("선택> ");

      int sel = getInt();

      switch (sel) {
      case 1:
        System.out.print("학생수> ");
        studentNum = getInt();
        scores = new int[studentNum];
        break;
      case 2:
        // no need to do array null check, because 'studentNum' is 0 by default
        for (int i = 0 ; i < studentNum ; i++) {
          System.out.printf("[%d]> ", i);
          scores[i] = getInt();
        }
        break;
      case 3:
        // no need to do array null check, because 'studentNum' is 0 by default
        for (int i = 0 ; i < studentNum ; i++) {
          System.out.printf("[%d]: %d", i, scores[i]);
          if ((i + 1) % 5 != 0) {
            if (i + 1 < studentNum) System.out.print(" | ");
          } else System.out.println();
        }
        System.out.println();
        break;
      case 4:
        int max = 0, sum = 0;
        double avg;
        if (scores == null) continue; // null check for early exit
        for (int i : scores) {
          sum += i;
          max = Math.max(max, i);
        }
        avg = (double) sum / studentNum;
        System.out.printf("최고 점수: %d, 평균 점수: %f%n", max, avg);
        break;
      case 5:
        run = false;
        break;
      }
    }
    System.out.println("프로그램 종료");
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
