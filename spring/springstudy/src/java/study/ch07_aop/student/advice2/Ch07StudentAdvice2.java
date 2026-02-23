package study.ch07_aop.student.advice2;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Ch07StudentAdvice2 {
  private String name;
  private int age;
  private int gradeNum;
  private int classNum;

  public void getStudentInfo() {
    System.out.println("이름: " + name + " | 나이: " + age + " | 학년: " + gradeNum + " | 반: " + classNum);
  }
}
