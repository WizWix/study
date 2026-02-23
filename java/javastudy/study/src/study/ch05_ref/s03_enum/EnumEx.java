package study.ch05_ref.s03_enum;

import helper.util.Typeof;

enum Season {
  SPRING("봄"), SUMMER("여름"), FALL("가을"), WINTER("겨울");

  final String season;

  Season(final String s) {
    this.season = s;
  }

  public String value() {
    return season;
  }
}

enum Week {
  MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

public class EnumEx {
  @SuppressWarnings("ConstantValue")
  public static void main(String[] args) {
    Week a = Week.MONDAY;
    Week b = Week.MONDAY;
    System.out.println(Typeof.withType(a));
    System.out.println("Week.MONDAY == Week.MONDAY : " + (a == b));

    Season c = Season.SPRING;
    System.out.println(Season.SPRING.value());
    System.out.println(Season.SUMMER.value());
    System.out.println(Season.FALL.value());
    System.out.println(Season.WINTER.value());
  }
}
