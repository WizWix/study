package study.ch03_oper.s02_operator;

import helper.util.Color;
import helper.util.Typeof;

@SuppressWarnings("ConstantValue")
public class CompOperEx {
  public static void main(String[] args) {
    final int n1 = 10;
    final int n2 = 10;
    final boolean r1 = n1 == n2;
    final boolean r2 = n1 != n2;
    final boolean r3 = n1 <= n2;
    System.out.printf("r1: %s, r2: %s, r3: %s%n", r1, r2, r3);

    System.out.println(Color.cyan + "------------" + Color.reset);
    final char c1 = 'A';
    final char c2 = 'B';
    final boolean r4 = c1 < c2;
    System.out.printf("r4: %s%n", r4);

    System.out.println(Color.cyan + "------------" + Color.reset);
    final int v1 = 1;
    final double v2 = 1.0;
    final double v3 = 0.1;
    final float v4 = 0.1F;
    System.out.printf("v1 = %s, v2 = %s, v3 = %s, v4 = %s%n", Typeof.withType(v1), Typeof.withType(v2),
                      Typeof.withType(v3), Typeof.withType(v4));
    System.out.printf("(v1 == v2): %s, (v3 == v4): %s, ((float) v3 == v4): %s%n", v1 == v2, v3 == v4, (float) v3 == v4);

    System.out.println(Color.cyan + "------------" + Color.reset);
    final String str1 = "JDK";
    final String str2 = "JDK"; // new String("JDK")
    System.out.println("str1 = " + Typeof.withType(str1) + ", str2 = " + Typeof.withType(str2));
    // noinspection StringEquality
    System.out.println("str1 == str2 = " + (str1 == str2)); // if str2 is 'new String()', this will be 'false'
    System.out.println("str1.equals(str2) = " + str1.equals(str2));
  }
}
