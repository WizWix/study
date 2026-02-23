package study.ch07_aop.calculator.proxy;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;

@Aspect
@Order(1)
public class Ch07ExecTimeAspect {
  @Pointcut("execution(* study.ch07_aop.calculator.decorator.Ch07Calculator.*(..))")
  public void pointcut() {
  }

  @Around("pointcut()")
  public Object measure(ProceedingJoinPoint j) throws Throwable {
    long start = System.nanoTime();
    try {
      return j.proceed();
    } finally {
      long end = System.nanoTime();
      String sig = j.getSignature().toShortString();
      System.out.printf("%s 실행 시간: %f ms%n", sig, (end - start) / 1_000_000.0);
    }
  }
}
