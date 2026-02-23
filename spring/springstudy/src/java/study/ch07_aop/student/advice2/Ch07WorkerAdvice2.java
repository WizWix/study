package study.ch07_aop.student.advice2;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Ch07WorkerAdvice2 {
  private String name;
  private int age;
  private String job;

  public void getWorkerInfo() {
    System.out.println("이름: " + name + " | 나이: " + age + " | 직업: " + job);
  }
}
