package study.ch06_lifecycle.message.bean;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.*;

@SuppressWarnings("LombokSetterMayBeUsed")
public class C06_MessageBeanImpl implements C06_MessageBean, BeanNameAware, BeanFactoryAware, InitializingBean, DisposableBean {
  private String name;
  private String greeting;
  private String beanName;
  private BeanFactory beanFactory;

  public C06_MessageBeanImpl() {
//    System.out.println("> MessageBean CTOR");
  }

  public void setName(String name) {
    this.name = name;
//    System.out.println("> MessageBean Name Setter");
  }

  public void setGreeting(String greeting) {
    this.greeting = greeting;
//    System.out.println("> MessageBean Greeting Setter");
  }

  @Override
  public void setBeanName(@NotNull String name) {
    this.beanName = name;
//    System.out.println("> MessageBean BeanName Setter");
  }

  public void setBeanFactory(@NotNull BeanFactory beanFactory) {
    this.beanFactory = beanFactory;
//    System.out.println("> MessageBean BeanFactory Setter");
  }

  public void init() {
//    System.out.println("> MessageBean init");
  }

  @Override
  public void destroy() {
//    System.out.println("> MessageBean destroy");
  }

  @Override
  public void afterPropertiesSet() {
//    System.out.println("> MessageBean afterPropertiesSet");
  }

  @Override
  public void sayHello() {
    System.out.println(greeting + name + "!");
    System.out.println(beanName);
    System.out.println(beanFactory);
  }
}
