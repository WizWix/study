package study.ch11_api;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class StringEx {
  @SuppressWarnings({ "CallToPrintStackTrace", "ConstantValue", "UnnecessaryCallToStringValueOf" })
  public static void main(String[] args) {
    byte[] sb1 = { 72, 101, 108, 108, 111, 32, 74, 97, 118, 97 };
    String sb1s1 = new String(sb1);
    String sb1s2 = new String(sb1, 6, 4);
    System.out.println(sb1s1);
    System.out.println(sb1s2);

    System.out.println("--------------------");

    boolean skip = true;

    try {
      byte[] sb2 = new byte[100];
      if (skip) {
        Arrays.fill(sb2, (byte) 97);
        System.out.println(new String(sb2));
      } else {
        System.out.print("Type> ");
        int sb2len = System.in.read(sb2);
        System.out.println(new String(sb2, 0, sb2len - 1));
      }
    } catch (IOException e) {
      e.printStackTrace();
    }

    System.out.println("--------------------");

    String ssn = "010624-1230123";
    char sn = ssn.charAt(7);
    if (sn == '1' || sn == '3') System.out.println("Male");
    else if (sn == '2' || sn == '4') System.out.println("Female");

    System.out.println("--------------------");

    String str1 = "JavaCoffee";
    for (int i = 0 ; i < str1.length() ; i++) System.out.print(str1.charAt(i) + " ");
    System.out.println();

    System.out.println("--------------------");

    String sv1 = "J";
    // noinspection StringOperationCanBeSimplified
    String sv2 = new String("J");
    // noinspection StringEquality,NewObjectEquality
    if (sv1 == sv2) System.out.println("sv1 == sv2");
    else System.out.println("sv1 != sv2");
    if (sv1.equals(sv2)) System.out.println("sv1 equals sv2");
    else System.out.println("sv1 not equals sv2");

    System.out.println("--------------------");

    String str2 = "동해물과 백두산이 마르고 닳도록";
    byte[] str2ba1 = str2.getBytes();
    System.out.printf("Length of byte[]: %d | %s%n", str2ba1.length, new String(str2ba1));
    try {
      byte[] str2ba2 = str2.getBytes("EUC-KR");
      System.out.printf("Length of byte[] (EUC-KR): %d | %s%n", str2ba2.length, new String(str2ba2));
      // noinspection CharsetObjectCanBeUsed
      byte[] str2ba3 = str2.getBytes("UTF-8");
      System.out.printf("Length of byte[] (UTF-8): %d | %s%n", str2ba3.length, new String(str2ba3));
      // noinspection CharsetObjectCanBeUsed
      byte[] str2ba4 = str2.getBytes("ASCII");
      System.out.printf("Length of byte[] (US-ASCII): %d | %s%n", str2ba4.length, new String(str2ba4));
    } catch (UnsupportedEncodingException e) {
      e.printStackTrace();
    }

    System.out.println("--------------------");

    String str3 = "This was a triumph. I'm making a note here: Huge success.";
    System.out.println("Location of 'tri': " + str3.indexOf("tri"));
    // noinspection IndexOfReplaceableByContains
    if (str3.indexOf("a") > -1) System.out.println("'a' is included");
    else System.out.println("'a' is not included");

    System.out.println("--------------------");

    String ssn2 = "1234561234567";
    if (ssn2.length() == 13) System.out.println("Correct length of SSN");
    else System.out.println("Incorrect length of SSN");

    System.out.println("--------------------");

    System.out.println(str3);
    System.out.println(str3.replace("here", "there"));

    System.out.println("--------------------");

    System.out.printf("SSN First Part: %s, SSN Second Part: %s%n", ssn.substring(0, 6), ssn.substring(7));

    System.out.println("--------------------");

    System.out.println(str3.toUpperCase());
    System.out.println(str3.toLowerCase());

    System.out.println("--------------------");

    String str4 = "                                  MP4 H265 AV1            ";
    System.out.println(str4.trim());

    System.out.println("--------------------");

    System.out.println(String.valueOf(10000));
    System.out.println(String.valueOf('c'));
    System.out.println(String.valueOf(10F));
    System.out.println(String.valueOf(1000.0));
    System.out.println(String.valueOf(10000000000000L));
  }
}
