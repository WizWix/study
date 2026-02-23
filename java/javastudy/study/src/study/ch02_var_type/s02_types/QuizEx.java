package study.ch02_var_type.s02_types;

import helper.util.Color;

import java.math.BigDecimal;

public class QuizEx {
  @SuppressWarnings({ "ConstantValue" })
  public static void main(String[] args) {
    // #### Q2 ####
    System.out.println(Color.cyan + "#### Q2 ####" + Color.reset);
    //    byte var1 = 200; // overflowing value (int -> byte)
    final byte var1 = (byte) 200;
    //    char var2 = 'AB'; // too many characters
    final char var2 = 'A';
    final char var3 = 65;
    //    long var4 = 50000000000; // overflowing value (> Integer.MAX_VALUE)
    final long var4 = 50000000000L;
    //    float var5 = 3.14; // invalid literal (double -> float)
    final float var5 = 3.14F;
    final double var6 = 100.0;
    //    String var7 = "나의 직업은 "개발자"입니다."; // non-escaped double quote
    final String var7 = "나의 직업은 \"개발자\"입니다.";
    //    boolean var8 = 0; // invalid casting (int -> boolean)
    final boolean var8 = Boolean.parseBoolean(String.valueOf(0));
    //    int var9 = 1e2; // invalid casting (double -> int)
    final int var9 = (int) 1e2;
    //    float = 1e2F; // no variable name
    final float var10 = 1e2F;
    System.out.println(var3);

    // #### Q3 ####
    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
    System.out.println("자바는");
    System.out.println("\n재미있는 \"프로그래밍\" 언어\n");
    System.out.println("입니다.");

    // #### Q4 ####
    System.out.println(Color.cyan + "#### Q4 ####" + Color.reset);
    //    double var11 = 2e-350; // too low floating point value
    final BigDecimal var11 = new BigDecimal("2e-350");
    System.out.println(var11); // var11.toPlainString()
  }
}
