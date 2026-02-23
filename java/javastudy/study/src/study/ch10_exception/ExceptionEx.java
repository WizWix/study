package study.ch10_exception;

/*
java.lang.Throwable
├ Error: Serious problems that a reasonable application should not try to catch.
│        Most such errors are abnormal conditions.
└ Exception: conditions that a reasonable application might want to catch.
  │          (Checked Exception): need to be declared in a method or constructor's throws clause
  └ RuntimeException: Thrown during the normal operation of the JVM
                      (Unchecked Exception): do not need to be declared in a method or constructor's throws clause
*/

import helper.ext.PrintStreamExtension;
import helper.ext.StringExtension;
import helper.ext.ThrowableExtension;
import lombok.experimental.ExtensionMethod;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

class Animal {}

class Cat extends Animal {}

class Dog extends Animal {}

class IAmLazyException extends RuntimeException {
  IAmLazyException() { this("I am lazy"); }

  IAmLazyException(String message) { super(message); }
}

@SuppressWarnings({ "StringOperationCanBeSimplified", "DataFlowIssue" })
@ExtensionMethod({ PrintStreamExtension.class, StringExtension.class, ThrowableExtension.class })
public class ExceptionEx {
  private static final String SEP = "=================================================================================================";

  public static void main(String[] args) {
    sep(1);
    try {
      // NullPointerException: Cannot invoke "String.toString()" because "data" is null
      String data = null;
      System.out.println(data.toString());
    } catch (Exception e) { e.println(); } finally { sep(2); }
    // 02 ----------------------------------------
    try {
      // ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0
      System.out.println("args[0] = " + args[0]);
      System.out.println("args[1] = " + args[1]);
    } catch (Exception e) { e.println(); } finally { sep(3); }
    // 03 ----------------------------------------
    try {
      // NumberFormatException: For input string: "a100"
      int vd3 = Integer.parseInt("100");
      int vd4 = Integer.parseInt("a100");
    } catch (Exception e) { e.println(); } finally { sep(4); }
    // 04 ----------------------------------------
    try {
      // ClassCastException: class Dog cannot be cast to class Cat (Dog and Cat are in module javastudy of loader 'app')
      Animal a = new Dog();
      Cat ac = (Cat) a;
    } catch (Exception e) { e.println(); } finally { sep(5); }
    // 05 ----------------------------------------
    try {
      // ArithmeticException: / by zero
      // noinspection NumericOverflow,divzero
      System.out.println("3.0 / 0 = " + (3.0 / 0));
      // noinspection NumericOverflow,divzero
      System.out.println("3 / 0 = " + (3 / 0));
    } catch (Exception e) { e.println(); } finally { sep(6); }
    // 06 ----------------------------------------
    try {
      // ArithmeticException: Below zero (Custom)
      System.out.println(add(2, -100)); // -98
      // noinspection NumericOverflow,divzero
      System.out.println(add(1, (int) (3.0 / 0))); // -2147483648 (overflowed)
    } catch (Exception e) { e.println(); } finally { sep(7); }
    // 07 ----------------------------------------
    try {
      // IAmLazyException: I am lazy (Custom)
      throw new IAmLazyException();
    } catch (Exception e) { e.println(); } finally { sep(8); }
    // 08 ----------------------------------------
    // 'some.txt' must be placed at the root of the project (the directory where 'src' is located at)
    try (BufferedReader br = new BufferedReader(new FileReader("some.txt", StandardCharsets.UTF_8))) {
      // FileNotFoundException: some.txt (지정된 파일을 찾을 수 없습니다)
      System.out.println(br.readLine());
      System.out.println(br.readLine());
      System.out.println(br.readLine());
      System.out.println(br.readLine());
      System.out.println(br.readLine());
    } catch (IOException e) {
      // IOException > FileNotFoundException
      e.println();
    } finally { sep(9); }
    // 09 ----------------------------------------
    try {
      // ArithmeticException: / by zero
      int[] ia = { 5, 4, 3, 2, 1, 0 };
      int k = 123456789;
      for (int i : ia) k /= i;
      System.out.println(k);
      // This won't be executed (ArithmeticException happens first)
      throw new UnsupportedOperationException("I was bored");
    } catch (ArithmeticException e) {
      System.out.println("ArithmeticException");
      e.println();
    } catch (Exception e) {
      // Catching 'Exception' should be placed at the last place of catch chain
      System.out.println(e.getClass().getSimpleName());
      e.println();
    } finally { sep(10); }
    // 10 ----------------------------------------
    try {
      // ClassNotFoundException: java.lang.String2
      Class<?> c = Class.forName("java.lang.String2");
    } catch (Exception e) { e.println(); } finally { sep(11); }
    // 11 ----------------------------------------
    try {
      // ClassNotFoundException: java.io.ObjectInputFilter$Config2
      // 'm1()' throws 'ClassNotFoundException'
      m1();
    } catch (Exception e) { e.println(); } finally { sep(12); }
    // 12 ----------------------------------------
    System.out.println("DONE");
  }

  private static void sep(int i) { System.out.printfn("%02d %s", i, SEP); }

  private static int add(int a, int b) {
    int r = a + b;
    if (r < 0) throw new ArithmeticException("Below zero");
    return r;
  }

  private static void m1() throws ClassNotFoundException {
    Class<?> c = Class.forName("java.io.ObjectInputFilter$Config2");
    System.out.println(c.getSimpleName());
  }
}
