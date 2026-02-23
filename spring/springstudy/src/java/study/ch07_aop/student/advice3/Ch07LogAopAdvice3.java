package study.ch07_aop.student.advice3;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

// 공통 기능 클래스 - 보안, 로깅, 트랜잭션 등
@Aspect
public class Ch07LogAopAdvice3 {
  @Pointcut("within(study.ch07_aop.student.advice3.*)")
  private void pointcut() {
  }

  @Around("pointcut()")
  public Object around(ProceedingJoinPoint jp) throws Throwable {
    String signature = jp.getSignature().toShortString();
    System.out.println(signature + " around start.");
    long st = System.nanoTime();
    try {
      return jp.proceed();
    } catch (Exception e) {
      System.out.println(e.getMessage());
    } finally {
      long et = System.nanoTime();
      System.out.println(signature + " around finished.");
      System.out.println(signature + " cost " + ((et - st) / 1_000_000.0) + " ms.");
    }
    throw new Exception("I want to throw an Exception");
  }

  @Before("pointcut()")
  public void beforeAdvice(JoinPoint jp) {
    System.out.println(jp.getSignature().toShortString() + " before");
  }

  @AfterReturning("pointcut()")
  public void afterReturningAdvice(JoinPoint jp) {
    System.out.println(jp.getSignature().toShortString() + " afterRunning");
  }

  @AfterThrowing("pointcut()")
  public void afterThrowingAdvice(JoinPoint jp) {
    System.out.println(jp.getSignature().toShortString() + " afterThrowing");
  }

  @After("pointcut()")
  public void afterAdvice(JoinPoint jp) {
    System.out.println(jp.getSignature().toShortString() + " after");
  }
}
