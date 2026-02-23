package study.ch07_aop.calculator.proxy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import study.ch07_aop.calculator.decorator.Ch07CalculatorImpl;

@Configuration
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class Ch07CalcAppContext {
  @Bean
  public Ch07ExecTimeAspect ch07ExecTimeAspect() {
    return new Ch07ExecTimeAspect();
  }

  @Bean
  public Ch07CalculatorImpl ch07Calculator() {
    return new Ch07CalculatorImpl();
  }

  @Bean
  public Ch07CalcCache ch07CalcCache() {
    return new Ch07CalcCache();
  }
}
