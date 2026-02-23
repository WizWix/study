package study.ch06_lifecycle.message;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class CustomBeanPostProcessor implements BeanPostProcessor {
  @Override
  public Object postProcessBeforeInitialization(@NotNull Object bean, @NotNull String beanName) throws BeansException {
    System.out.println("beforeInitialization");
    return bean;
  }

  @Override
  public Object postProcessAfterInitialization(@NotNull Object bean, @NotNull String beanName) throws BeansException {
    System.out.println("afterInitialization");
    return bean;
  }
}
