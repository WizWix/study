package task.task05;

public class ArrayTest8 {
  public static void main(String[] args) {
    int[][] recArr = new int[5][5]; // reset to 0
    for (int i = 0 ; i < recArr.length ; i++)
      for (int j = 0 ; j < recArr[i].length ; j++)
        if (i == 0 || i == recArr.length - 1 || j == 0 || j == recArr[i].length - 1) recArr[i][j] = 1;

    for (final int[] is : recArr) {
      for (final int i : is) System.out.print(i + " ");
      System.out.println();
    }
  }
}
