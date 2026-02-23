package study.ch05_ref.s01_ref;

import helper.util.Typeof;

import java.util.Scanner;

/// # Java Runtime Data Area
/// ## JVM Area
/// - Method Area
/// - Heap Area<br>
///   (-Xmx, -Xms)
/// ## Thread Area
/// - Stack Area
/// - PC Register Area
/// - Native Method Stack<br>
///   (for Java Native Interface(JNI))
@SuppressWarnings({ "ConstantValue", "StringEquality", "StringOperationCanBeSimplified" })
public class RefEx {
  public static void main(String[] args) {
    int a = 10; // Primitive Variable: Storing Value in Stack (in per-thread area)
    String b = "TEST"; // Reference Variable: Storing Pointer in Heap (in per-JVM area)
    Scanner c = new Scanner(System.in); // ref
    String d = null; // Storing 'null'
    System.out.print(a);
    System.out.print(" ");
    System.out.print(b);
    System.out.println();
    System.out.println(c); // too long, move to next line
    System.out.println(d);
    //    System.out.println(d.length()); // Invoking 'NullPointerException'

    System.out.println("------------");

    String s1 = "김자바";
    String s2 = "김자바";
    String s3 = new String("김자바");
    String s4 = new String("김자바");
    System.out.printf("%s, %s, %s, %s%n", Typeof.withType(s1), Typeof.withType(s2), Typeof.withType(s3), Typeof.withType(s4));
    // When using literal, Strings with same content shares same reference
    System.out.println("s1(Literal) == s2(Literal) : " + (s1 == s2));
    System.out.println("s1(Literal) == s3(Object) : " + (s1 == s3));
    System.out.println("s3(Object) == s4(Object) : " + (s3 == s4));
    System.out.println("s1.equals(s2) : " + s1.equals(s2));
    System.out.println("s1.equals(s3) : " + s1.equals(s3));
    System.out.println("s3.equals(s4) : " + s3.equals(s4));

    System.out.println("------------");

    String v1 = String.valueOf(1000);
    System.out.println(Typeof.withType(v1));
  }
}
