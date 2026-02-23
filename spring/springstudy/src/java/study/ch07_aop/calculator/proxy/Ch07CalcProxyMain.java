package study.ch07_aop.calculator.proxy;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.ch07_aop.calculator.decorator.Ch07Calculator;

public class Ch07CalcProxyMain {
  public static void main(String[] args) {
    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(Ch07CalcAppContext.class);
    Ch07Calculator c = ctx.getBean("ch07Calculator", Ch07Calculator.class);
    System.out.println("c.factorial(5) = " + c.factorial(5));
    System.out.println("c.factorial(5) = " + c.factorial(5));
    System.out.println("c.factorial(5) = " + c.factorial(5));
    System.out.println("c.factorial(5) = " + c.factorial(5));
    System.out.println("c.factorial(4) = " + c.factorial(4));
    System.out.println("c.factorial(4) = " + c.factorial(4));
    System.out.println("c.factorial(4) = " + c.factorial(4));
    System.out.println("c.factorial(2) = " + c.factorial(2));
    System.out.println("c.factorial(2) = " + c.factorial(2));
    System.out.println("c.factorial(2) = " + c.factorial(2));
    System.out.println("c.factorial(10) = " + c.factorial(10));
    System.out.println("c.factorial(10) = " + c.factorial(10));
    System.out.println("c.factorial(10) = " + c.factorial(10));
    //System.out.println(c.getClass().getName());
    ctx.close();
  }
}
