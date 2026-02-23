package study.ch02_start;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import study.ch02_start.bean.Greeter;
import study.ch02_start.bean.Hello;
import study.ch02_start.bean.IMyBean;

public class AppConfigAMain {
  // Run this without 'Run Tomcat' configuration! Use green arrow at the left of the code panel.
  public static void main(String[] args) {
    var ctx = new AnnotationConfigApplicationContext(AppConfigA.class);
    var g1 = ctx.getBean("c02_greeter", Greeter.class);
    var g2 = ctx.getBean("c02_greeter", IMyBean.class); // Greeter: can use Interface instead
    var h1 = ctx.getBean("c02_hello", Hello.class);
    String msg = g1.hello("스프링");
    System.out.println(msg);
    // Bean is singleton by default
    System.out.println("g1 == g2: " + (g1 == g2)); // true
    System.out.println(h1.hello());
    System.out.println(h1.hello("홍길동"));
    ctx.close();

    var ctx2 = new ClassPathXmlApplicationContext("study/ch02/mybeans.xml");
    var g3 = ctx2.getBean("c02_gtr", Greeter.class);
    var g4 = ctx2.getBean("c02_hlo", IMyBean.class); // Hello: can use Interface instead
    g3.setFormat("%s, HELLO!"); // To use 'setFormat()', it must be Greeter, not IMyBean
    System.out.println(g3.hello("ㅁㅁㅁ"));
    System.out.println(g4.hello("ㅇㅇㅇ"));
    ctx2.close();
  }
}
