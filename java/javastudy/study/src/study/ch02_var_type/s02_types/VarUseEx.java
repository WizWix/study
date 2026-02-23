package study.ch02_var_type.s02_types;

public class VarUseEx {
  public static void main(String[] args) {
    final int hour = 3;
    final int minute = 5;
    System.out.println(hour + "시간 " + minute + "분");

    final int totalMinute = hour * 60 + minute;
    System.out.println("총 " + totalMinute + "분");
  }
}
