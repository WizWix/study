package study.ch02_start;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.ch02_start.bean.Student;

public class AppConfigBMain {
  // Run this without 'Run Tomcat' configuration! Use green arrow at the left of the code panel.
  public static void main(String[] args) {
    var ctx = new AnnotationConfigApplicationContext(AppConfigB.class);
    var s1 = ctx.getBean("c02_studentA", Student.class);
    var s2 = ctx.getBean("c02_studentB", Student.class);
    System.out.println(s1);
    System.out.println(s2);
    ctx.close();
  }
}
