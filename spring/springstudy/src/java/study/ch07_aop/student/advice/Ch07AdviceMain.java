package study.ch07_aop.student.advice;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Ch07AdviceMain {
  public static void main(String[] args) {
    AbstractApplicationContext ctx = new ClassPathXmlApplicationContext("study/ch07/ch07_student_advice.xml");
    Ch07StudentAdvice s = ctx.getBean("ch07_student_advice", Ch07StudentAdvice.class);
    s.getStudentInfo();
    System.out.println("----");
    Ch07WorkerAdvice w = ctx.getBean("ch07_worker_advice", Ch07WorkerAdvice.class);
    w.getWorkerInfo();
    ctx.close();
  }
}
