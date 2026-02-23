package task.task05;

public class ArrayTest1 {
  public static void main(String[] args) {
    int[] ages = new int[3];
    String[] names = new String[3];
    ages[0] = 1;
    ages[1] = 2;
    ages[2] = 3;
    names[0] = "홍길동";
    names[1] = "알파고";
    names[2] = "베타고";

    for (int i = 0 ; i < 3 ; i++) {
      System.out.printf("ages[%d] = %d%n", i, ages[i]);
      System.out.printf("names[%d] = %s%n", i, names[i]);
    }
  }
}
