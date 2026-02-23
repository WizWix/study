package task.task05;

public class ArrayTest7 {
  public static void main(String[] args) {
    int[][] multArr = new int[2][2];
    char c = 'A';

    for (int i = 0 ; i < multArr.length ; i++)
      for (int j = 0 ; j < multArr[i].length ; j++)
        multArr[i][j] = c++;

    for (int i = 0 ; i < multArr.length ; i++)
      for (int j = 0 ; j < multArr[i].length ; j++)
        System.out.printf("multiArray[%d][%d] = %s%n", i, j, (char) multArr[i][j]);
    //        System.out.printf("multiArray[%d][%d] = %s%n", i, j, multArr[i][j]);
  }
}
