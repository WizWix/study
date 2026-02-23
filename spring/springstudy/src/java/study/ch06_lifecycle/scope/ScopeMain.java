package study.ch06_lifecycle.scope;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ScopeMain {
  public static void main(String[] args) {
    ConfigurableApplicationContext ctx1 = new ClassPathXmlApplicationContext("study/ch06/ch06_scope.xml");
    ScopeTest s1 = (ScopeTest) ctx1.getBean("singleTest");
    ScopeTest s2 = (ScopeTest) ctx1.getBean("singleTest");
    ScopeTest s3 = (ScopeTest) ctx1.getBean("singleTest");
    System.out.println(s1);
    System.out.println(s2);
    System.out.println(s3);
    ScopeTest s4 = (ScopeTest) ctx1.getBean("protoTest");
    ScopeTest s5 = (ScopeTest) ctx1.getBean("protoTest");
    ScopeTest s6 = (ScopeTest) ctx1.getBean("protoTest");
    System.out.println(s4);
    System.out.println(s5);
    System.out.println(s6);

    ctx1.close();
  }
}
