package study.ch11_api;

import helper.ext.PrintStreamExtension;
import helper.ext.StringExtension;
import lombok.experimental.ExtensionMethod;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Objects;

import static helper.util.Typeof.withType;

@SuppressWarnings("ClassCanBeRecord")
class StudentQ {
  private final String num;

  public StudentQ(final String num) { this.num = num; }

  public String getStudentNum() { return this.num; }

  // Compare order: 'hashCode()' -> 'equals()'

  @Override
  public int hashCode() { return Objects.hashCode(num); }

  @Override
  public boolean equals(final Object o) {
    if (!(o instanceof final StudentQ student)) return false;
    return Objects.equals(num, student.num);
  }
}

class MemberQ {
  private final String id;
  private final String name;

  public MemberQ(final String id, final String name) {
    this.id = id;
    this.name = name;
  }

  @Override
  public String toString() { return "Member[id=%s][name=%s]".formatted(this.id, this.name); }

  public String toSuperString() { return super.toString(); }
}

@ExtensionMethod({ PrintStreamExtension.class, StringExtension.class })
public class QuizEx {
  public static void main(String[] args) {
    HashMap<StudentQ, String> m = new HashMap<>();
    m.put(new StudentQ("1"), "95");
    m.put(new StudentQ("2"), "100");
    m.put(new StudentQ("2"), "10");
    System.out.println("1번 학생 점수:", m.get(new StudentQ("1")));
    System.out.println("2번 학생 점수:", m.get(new StudentQ("2")));

    System.out.printSep('=');

    MemberQ mb = new MemberQ("blue", "이파란");
    System.out.println(mb);
    System.out.println(mb.toSuperString());

    System.out.printSep('=');

    byte[] sb1 = { 73, 32, 108, 111, 118, 101, 32, 121, 111, 117 };
    System.out.println(new String(sb1));
    System.out.println(new String(sb1, StandardCharsets.US_ASCII));
    System.out.println(new String(sb1, Charset.forName("EUC-KR")));

    System.out.printSep('=');

    String s1 = "모든 프로그램은 자바 언어로 개발될 수 있다.";
    int s1i = s1.indexOf("자바");
    // noinspection ConstantValue
    if (s1i == -1) System.out.println("'자바' 문자열 미포함");
    else {
      System.out.println("'자바' 문자열 포함");
      System.out.println(s1, "->", s1.replace("자바", "Java"));
    }

    System.out.printSep('=');

    Integer i1 = 100;
    Integer i2 = 100;
    Integer i3 = 500;
    Integer i4 = 500;
    // noinspection NumberEquality
    "i1(%s) == i2(%s): %s".formatted(withType(i1), withType(i2), i1 == i2).println();
    // noinspection NumberEquality
    "i3(%s) == i4(%s): %s".formatted(withType(i3), withType(i4), i3 == i4).println();

    // This is because of 'Integer Cache', specified in Java Language Specifications.
    // JVM creates Integer instances between -128 and 127 (or value provided by '-XX:AutoBoxCacheMax=<size>') and use them instead of creating new Integer instance.

    System.out.printSep('=');

    System.out.println(Integer.parseInt("200"));
    // noinspection UnnecessaryCallToStringValueOf
    System.out.println(String.valueOf(150));
  }
}
