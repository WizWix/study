package study.ch07_aop.student.advice2;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Ch07Advice2Main {
  public static void main(String[] args) {
    AbstractApplicationContext ctx = new ClassPathXmlApplicationContext("study/ch07/ch07_student_advice2.xml");
    Ch07StudentAdvice2 s = ctx.getBean("ch07_student_advice2", Ch07StudentAdvice2.class);
    s.getStudentInfo();
    System.out.println("----");
    Ch07WorkerAdvice2 w = ctx.getBean("ch07_worker_advice2", Ch07WorkerAdvice2.class);
    w.getWorkerInfo();
    ctx.close();
  }
}
