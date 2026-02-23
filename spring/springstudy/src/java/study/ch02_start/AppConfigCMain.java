package study.ch02_start;

import org.springframework.context.support.GenericXmlApplicationContext;
import study.ch02_start.bean.Student;

public class AppConfigCMain {
  // Run this without 'Run Tomcat' configuration! Use green arrow at the left of the code panel.
  public static void main(String[] args) {
    var ctx = new GenericXmlApplicationContext("study/ch02/student2.xml");
    var s1 = ctx.getBean("c02_studentC", Student.class);
    var s2 = ctx.getBean("c02_studentD", Student.class);
    System.out.println(s1);
    System.out.println(s2);
  }
}
