package task.task04;

import helper.util.Color;

public class Cond {
  @SuppressWarnings({ "ConstantValue", "ManualMinMaxCalculation", "DataFlowIssue", "SuspiciousNameCombination", "DuplicateBranchesInSwitch",
                      "CommentedOutCode", "RedundantSuppression", "UseCompareMethod"
  })
  public static void main(String[] args) {
    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    int n = 20;
    if (n % 2 == 0) System.out.println("짝수");
    else System.out.println("홀수"); // 'else' is required

    double x = 3.8, y = 4.9;
    double max = x > y ? x : y;
    double min = x < y ? x : y; // was '? y : x'
    System.out.printf("최대: %f%n", max);
    System.out.printf("최소: %f%n", min);

    n = 5;
    switch (n % 3) {
    case 0:
      System.out.println("3의 배수");
      break; // 'break' is required
    case 1, 2:
      System.out.println("3의 배수 아님");
      break;
    }

    int x1 = 20;
    // invalid use of 'switch' (switch condition cannot be 'boolean')
    if (x1 > 0) System.out.println("양수");
    else if (x1 < 0) System.out.println("음수");
    else System.out.println("0");
    //
    switch (x1 > 0 ? 1 : x1 < 0 ? -1 : 0) { // nah
    case 1:
      System.out.println("양수");
    case 0:
      System.out.println("0");
    case -1:
      System.out.println("음수");
    }

    System.out.println(Color.cyan + "#### Q2 ####" + Color.reset);
    int tCount = 0, tMax = 0, tMin = 0, tX = 0, tY = 0;
    //
    //    if (tX >= 20 || tX < 60) tCount++;
    //
    //    if (tX > tY) {
    //      tMax = tX;
    //      tMin = tY;
    //    } else if (tX < tY) {
    //      tMax = tY;
    //      tMin = tX;
    //    }
    //
    //    if (tX > 1 && tX < 20) tY = tX;
    //
    //    for (;true;) {}
    //
    //    while (true) {}

    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
    int op = 2, m = 1;
    switch (op) {
    case 1:
      m++;
      break;
    case 2:
    case 3:
    case 4:
      m++;
    }
    System.out.println(m);
    //
    int score = 99;
    char grade;
    // noinspection EnhancedSwitchMigration
    switch (score / 10) {
    case 10:
    case 9:
      grade = 'A';
      break;
    case 8:
      grade = 'B';
      break;
    case 7:
      grade = 'C';
      break;
    case 6:
      grade = 'D';
      break;
    default:
      grade = 'F';
      break;
    }
    System.out.println(grade);
  }
}
