package task.task02;

public class NumberTable {
  public static void main(String[] args) {
    for (int num = 0 ; num < 15 ; num++) {
      int x = num + 1;
      System.out.format("DEC: %1$d\t| BIN: %2$s\t| OCT: %1$o\t| HEX: %1$x %n", x, Integer.toBinaryString(x));
    }
  }
}
