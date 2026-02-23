package study.ch07_aop.student.advice3;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Ch07Advice3Main {
  public static void main(String[] args) {
    AbstractApplicationContext ctx = new ClassPathXmlApplicationContext("study/ch07/ch07_student_advice3.xml");
    // GenericXmlApplicationContext ctx = new GenericXmlApplicationContext("classpath:ch07_student_advice3.xml");
    Ch07StudentAdvice3 s = ctx.getBean("ch07_student_advice3", Ch07StudentAdvice3.class);
    s.getStudentInfo();
    System.out.println("--------------------------------------------------------------------------------");
    Ch07WorkerAdvice3 w = ctx.getBean("ch07_worker_advice3", Ch07WorkerAdvice3.class);
    w.getWorkerInfo();
    ctx.close();
  }
}
