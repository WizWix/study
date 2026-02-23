package study.ch06_lifecycle.message;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.ch06_lifecycle.message.bean.C06_MessageBean;

public class C06_LifeCycleMain {
  public static void main(String[] args) {
    ConfigurableApplicationContext factory = new AnnotationConfigApplicationContext(C06_AppContext.class);
    C06_MessageBean bean = factory.getBean("ch06_msgBean", C06_MessageBean.class);
    // ConfigurableApplicationContext factory = new ClassPathXmlApplicationContext("study/ch06/ch06_msgbean.xml");
    // C06_MessageBean bean = factory.getBean("ch06_msgBean2", C06_MessageBean.class);
    bean.sayHello();
    factory.close();
  }
}
