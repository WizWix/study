package study.ch05_ref.s02_arr;

import helper.util.Color;
import helper.util.Range;

import java.util.Arrays;
import java.util.Scanner;

@SuppressWarnings("MismatchedReadAndWriteOfArray")
public class ArrBEx {
  public static void main(String[] args) {
    boolean skipArgs = true;

    System.out.println(Color.cyan + "############" + Color.reset);
    int[] scores = { 83, 90, 87 };
    for (int i = 0 ; i < scores.length ; i++) System.out.printf("scores[%d] = %d, ", i, scores[i]);
    System.out.println();
    int sum = 0, avg;
    for (int s : scores) sum += s;
    avg = sum / 3;
    System.out.println("합: " + sum + " 평균: " + avg);

    System.out.println(Color.cyan + "############" + Color.reset);
    int[] arr1 = new int[3];
    double[] arr2 = new double[3];
    String[] arr3 = new String[3];
    for (int i : arr1) System.out.printf("%s ", i);
    System.out.println();
    for (double d : arr2) System.out.printf("%s ", d);
    System.out.println();
    for (String s : arr3) System.out.printf("%s ", s);
    System.out.println();

    System.out.println(Color.cyan + "############" + Color.reset);
    if (args.length > 0) {
      for (String a : args) System.out.printf("\"%s\" ", a);
      System.out.println();
    } else if (!skipArgs) {
      System.out.print("Argument List is empty, type your own argument list here: ");
      try (Scanner sc = new Scanner(System.in)) {
        String input = sc.nextLine();
        args = input.split(" ");
        for (String a : args) System.out.printf("\"%s\" ", a);
        System.out.println();
      }
    }

    System.out.println(Color.cyan + "############" + Color.reset);
    int[][] mscores = new int[2][3];
    for (int i : new Range(mscores.length))
      for (int j : new Range(mscores[i].length)) System.out.printf("mscores[%d][%d]=%d%n", i, j, mscores[i][j]);
    //    for (int i : new Range(mscores.length)) for (int j : new Range(mscores[i].length)) mscores[i][j] = (int) (Math.random() * 10 + 1);
    System.out.println("------------");
    mscores[0] = new int[] { 10, 220, 330 };
    mscores[1] = new int[] { 50, 971, 818 };
    System.out.println(Arrays.deepToString(mscores));

    System.out.println(Color.cyan + "############" + Color.reset);
    // noinspection StringOperationCanBeSimplified
    String[] strArr = { "Java", "Java", new String("Java") };
    System.out.println(Arrays.deepToString(strArr));
    // noinspection StringEquality
    System.out.printf("In strArr: [0] == [1] = %s, [0] == [2] = %s, [0].equals([2]) = %s%n", strArr[0] == strArr[1], strArr[0] == strArr[2],
                      strArr[0].equals(strArr[2]));

    System.out.println(Color.cyan + "############" + Color.reset);
    int[] a1 = { 1, 2, 3 };
    int[] a2 = new int[5];
    int[] a3 = new int[5];
    for (int i : new Range(3)) a2[i] = a1[i];
    System.arraycopy(a1, 0, a3, 0, a1.length);
    System.out.println(Arrays.toString(a1));
    System.out.println(Arrays.toString(a2));
    System.out.println(Arrays.toString(a3));

    System.out.println(Color.cyan + "############" + Color.reset);
    test(StudentEx.std);
  }

  private static void test(Student[] s) {
    for (Student st : s) System.out.println(st);
  }
}
