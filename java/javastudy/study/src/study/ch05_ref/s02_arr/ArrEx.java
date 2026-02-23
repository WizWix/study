package study.ch05_ref.s02_arr;

import helper.util.Color;
import helper.util.Range;
import helper.util.Typeof;

import java.util.Arrays;

public class ArrEx {
  public static void main(String[] args) {
    // Array = Reference Variable: Storing Pointer in Heap (in per-JVM area)
    int[] ai = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 0 }; // 'new int[]' is optional
    @SuppressWarnings("CStyleArrayDeclaration")
    String as[] = new String[] { "Don't fail me", "마리오네트", "Surprise me", "자 춤춰라" }; // This is C-Style array declaration

    System.out.println(Typeof.withType(ai));
    System.out.println(Typeof.withType(as));

    for (int i : ai) System.out.printf("\"%s\" ", i);
    System.out.println();
    for (String s : as) System.out.printf("\"%s\" ", s);
    System.out.println();

    System.out.println(Color.cyan + "############" + Color.reset);
    int[] ai2 = new int[10];
    // I'm lazy to type 'ai2[0] = 1' for 10 times
    for (int i : new Range(10)) ai2[i] = i + 1;
    for (int i : ai2) System.out.printf("\"%s\" ", i);
    System.out.println();

    System.out.println(Color.cyan + "############" + Color.reset);
    String[] as2 = new String[5];
    as2[0] = "홍길동1";
    as2[1] = "홍길동2";
    as2[2] = "홍길동3";
    as2[3] = "홍길동4";
    as2[4] = "홍길동5";
    for (String s : as2) System.out.printf("\"%s\" ", s);
    System.out.println();

    System.out.println(Color.cyan + "############" + Color.reset);
    // int[3]: One Dimension Array 일차원 배열
    int[] a1 = { 1, 2, 3 };
    System.out.println(Arrays.toString(a1));
    // int[4][3]: Two Dimension Array 이차원 배열
    int[][] a2 = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 }, { 10, 11, 12 } };
    System.out.println(Arrays.deepToString(a2));
    // int[5][]: Jagged Array 가변 배열
    int[][] a21 = { { 1, 2, 3 }, { 4 }, { 5, 6, 7, 8, 9 }, { 10, 11 }, { 12, 13, 14, 15, 16, 17, 18 }, { 19 } };
    System.out.println(Arrays.deepToString(a21));
    for (int i : new Range(a21.length)) {
      System.out.println("-- " + i + " --");
      for (int j : new Range(a21[i].length))
        System.out.printf("a21[%d][%d]=%d%n", i, j, a21[i][j]);
    }
  }
}
