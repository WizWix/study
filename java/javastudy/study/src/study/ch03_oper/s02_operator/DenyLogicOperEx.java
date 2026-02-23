package study.ch03_oper.s02_operator;

public class DenyLogicOperEx {
  @SuppressWarnings("ConstantValue")
  public static void main(String[] args) {
    boolean play = true;
    System.out.println(play);

    play = !play;
    System.out.println(play);

    play = !play;
    System.out.println(play);
  }
}
