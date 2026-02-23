package task.task06.p2;

import task.task06.Util;

import java.text.MessageFormat;

public class Member {
  public final String name;
  public final double height;
  public final double weight;
  public final int age;
  public final String telLast;
  public double broca;

  // prevent manual instance creation
  private Member(final String name, final double height, final double weight, final int age, final String telLast) {
    this.name = name;
    this.height = height;
    this.weight = weight;
    this.age = age;
    this.telLast = telLast;

    this.broca = getBroca();
  }

  // Broca Index
  public double getBroca() { return ((this.height - 100) * 0.9) - this.weight; }

  public static Member createNew() {
    System.out.print("이름: ");
    String name = Util.getStr();
    System.out.print(name + "의 키: ");
    double height = Util.getDouble();
    System.out.print(name + "의 몸무게: ");
    double weight = Util.getDouble();
    System.out.print(name + "의 나이: ");
    int age = Util.getInt();
    System.out.print(name + "의 전화번호 뒷자리: ");
    String telLast = Util.getStr();

    return new Member(name, height, weight, age, telLast);
  }

  public String getObesity() {
    this.broca = getBroca();
    String w = (this.broca > 0) ? "저체중" : (this.broca == 0) ? "정상체중" : "과체중";
    return String.format("%s님은 %s 입니다. (차이값: %.2f)", this.name, w, Math.abs(this.broca));
  }

  @Override
  public String toString() {
    return MessageFormat.format("이름: {0}\n{0}님의 키: {1}\n{0}님의 몸무게: {2}\n{0}님의 나이: {3}\n{0}님의 전화번호 뒷자리: {4}", this.name, this.height, this.weight,
                                this.age, this.telLast);
  }
}
