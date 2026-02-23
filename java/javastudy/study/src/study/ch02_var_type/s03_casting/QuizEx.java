package study.ch02_var_type.s03_casting;

import helper.util.Color;

public class QuizEx {
  static final byte byteValue = 10;
  static final char charValue = 'A';
  static final double doubleValue = 5.7;
  static final float floatValue = 2.5F;
  static final int intValue = 10;
  static final String stringValue = "A";

  public static void main(String[] args) {
    // #### Q1 ####
    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    final int intValue1 = QuizEx.byteValue;
    final int intValue2 = QuizEx.charValue;
    final short shortValue1 = (short) QuizEx.charValue; // short: -32768 ~ 32767, char: 0 ~ 65535
    final double doubleValue1 = QuizEx.byteValue;

    // #### Q2 ####
    System.out.println(Color.cyan + "#### Q2 ####" + Color.reset);
    final double var1 = QuizEx.intValue;
    final byte var2 = (byte) QuizEx.intValue;
    final int var3 = (int) QuizEx.doubleValue;
    //    char var4 = (char) stringValue; // 'String' cannot be casted into 'char'

    // #### Q3 ####
    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
    final byte result1 = (byte) (QuizEx.byteValue + QuizEx.byteValue); // casting (int -> byte) was required
    final int result2 = 5 + QuizEx.byteValue;
    final float result3 = 5 + QuizEx.floatValue;
    final double result4 = 5 + QuizEx.doubleValue;

    // #### Q4 ####
    System.out.println(Color.cyan + "#### Q4 ####" + Color.reset);
    final short s1 = 1;
    final short s2 = 2;
    final int i1 = 3;
    final int i2 = 4;
    final short result5 = (short) (s1 + s2); // casting (int -> short) was required
    final int result6 = i1 + i2;

    // #### Q5 ####
    System.out.println(Color.cyan + "#### Q5 ####" + Color.reset);
    final char c1 = 'a';
    final char c2 = (char) (c1 + 1); // casting (int -> char) was required
    System.out.println(c2);

    // #### Q6 ####
    System.out.println(Color.cyan + "#### Q6 ####" + Color.reset);
    final int x = 5;
    final int y = 2;
    final double result7 = (double) x / y;
    System.out.println(result7);

    // #### Q7 ####
    System.out.println(Color.cyan + "#### Q7 ####" + Color.reset);
    System.out.printf("%.1f%n", result7);

    // #### Q8 ####
    System.out.println(Color.cyan + "#### Q8 ####" + Color.reset);
    final double dvar1 = 3.5;
    final double dvar2 = 2.7;
    final int result8 = (int) (dvar1 + dvar2);
    System.out.println(result8);

    // #### Q9 ####
    System.out.println(Color.cyan + "#### Q9 ####" + Color.reset);
    final long qvar1 = 2L;
    final float qvar2 = 1.8F;
    final double qvar3 = 2.5;
    final String qvar4 = "3.9";
    final int result9 = (int) (qvar1 + qvar2 + qvar3) + (int) Double.parseDouble(qvar4);
    System.out.println(result9);

    // #### Q10 ####
    System.out.println(Color.cyan + "#### Q10 ####" + Color.reset);
    final String str1 = 2 + 3 + "";
    final String str2 = 2 + "" + 3;
    final String str3 = "" + 2 + 3;
    System.out.printf("%s %s %s%n", str1, str2, str3);

    // #### Q11 ####
    System.out.println(Color.cyan + "#### Q11 ####" + Color.reset);
    final byte bvar1 = Byte.parseByte("10");
    final int bvar2 = Integer.parseInt("1000");
    final float bvar3 = Float.parseFloat("20.5");
    final double bvar4 = Double.parseDouble("3.14159");
    System.out.printf("%s %s %s %s%n", bvar1, bvar2, bvar3, bvar4);
  }
}
