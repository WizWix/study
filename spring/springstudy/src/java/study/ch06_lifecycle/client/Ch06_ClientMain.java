package study.ch06_lifecycle.client;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Ch06_ClientMain {
  public static void main(String[] args) {
    ConfigurableApplicationContext ctx = new AnnotationConfigApplicationContext(Ch06_ClientAppContext.class);
    Ch06_Client c1 = ctx.getBean(Ch06_Client.class);
    Ch06_Client c2 = ctx.getBean(Ch06_Client.class);
    Ch06_Client2 c3 = ctx.getBean(Ch06_Client2.class);
    Ch06_Client2 c4 = ctx.getBean(Ch06_Client2.class);
    c1.send();
    c3.send();
    System.out.println(c1);
    System.out.println(c2);
    System.out.println(c3);
    System.out.println(c4);
    ctx.close();
  }
}
