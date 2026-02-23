package study.ch07_aop.calculator.proxy;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;

import java.util.HashMap;
import java.util.Map;

@Aspect
@Order(2)
public class Ch07CalcCache {
  private final Map<Long, Object> cache = new HashMap<>();

  @Pointcut("execution(* study.ch07_aop.calculator.decorator.Ch07Calculator.*(long))")
  public void cacheTarget() {
  }

  @Around("cacheTarget()")
  public Object execute(ProceedingJoinPoint j) throws Throwable {
    Long num = (Long) j.getArgs()[0];
    if (cache.containsKey(num)) {
      System.out.printf("CacheAspect Cache에서 구함[%d]%n", num);
      return cache.get(num);
    }
    Object r = j.proceed();
    System.out.printf("CacheAspect Cache에 추가[%d]%n", num);
    cache.put(num, r);
    return r;
  }
}
