package study.ch03_oper.s02_operator;

@SuppressWarnings("ConstantValue")
public class CondOperEx {
  public static void main(String[] args) {
    final int s = 85;
    char g = (s > 90) ? 'A' : (s > 80) ? 'B' : 'C';
    System.out.printf("%d점은 %s등급입니다", s, g);
  }
}
