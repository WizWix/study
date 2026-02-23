package task.task06.p1;

import task.task06.Util;

public class Student {
  public final String name;
  public final int kor;
  public final int math;
  public final int eng;

  // prevent manual instance creation
  private Student(final String name, final int kor, final int math, final int eng) {
    this.name = name;
    this.kor = kor;
    this.math = math;
    this.eng = eng;
  }

  public static Student createNew() {
    System.out.print("학생 이름: ");
    String name = Util.getStr();
    System.out.printf("%s의 국어 점수: ", name);
    int kor = Util.getInt();
    System.out.printf("%s의 영어 점수: ", name);
    int eng = Util.getInt();
    System.out.printf("%s의 수학 점수: ", name);
    int math = Util.getInt();

    return new Student(name, kor, math, eng);
  }

  public void printAvg() {
    System.out.println(this.name + "의 평균: " + avg());
  }

  public double avg() { return (double) sum() / 3; }

  public int sum() { return this.kor + this.math + this.eng; }

  public void printSum() {
    System.out.println(this.name + "의 총점: " + sum());
  }
}
