package study.ch07_aop.student.advice2;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;

// 공통 기능 클래스 - 보안, 로깅, 트랜잭션 등
@SuppressWarnings("unused")
public class Ch07LogAopAdvice2 {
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

  public void beforeAdvice(JoinPoint jp) {
    System.out.println(jp.getSignature().toShortString() + " before");
  }

  public void afterReturningAdvice(JoinPoint jp) {
    System.out.println(jp.getSignature().toShortString() + " afterRunning");
  }

  public void afterThrowingAdvice(JoinPoint jp) {
    System.out.println(jp.getSignature().toShortString() + " afterThrowing");
  }

  public void afterAdvice(JoinPoint jp) {
    System.out.println(jp.getSignature().toShortString() + " after");
  }
}
