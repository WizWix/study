package study.ch03_oper.s02_operator;

public class StrConcatEx {
  public static void main(String[] args) {
    final String str1 = "JDK " + 21.0;
    final String str2 = str1 + " 특징";
    System.out.println("str1 = " + str2);
    final String str3 = "JDK " + 2 + 1.0;
    final String str4 = 2 + 1.0 + " JDK";
    System.out.println("str3 = " + str3 + ", str4 = " + str4);
  }
}
