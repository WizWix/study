package study.ch03_oper.s02_operator;

public class CharOperEx {
  public static void main(String[] args) {
    final char c1 = 'A' + 1;
    final char c2 = 'A';
    final char c3 = (char) (c2 + 1);
    System.out.printf("c1: %c, c2: %c, c3: %c%n", c1, c2, c3);
  }
}
