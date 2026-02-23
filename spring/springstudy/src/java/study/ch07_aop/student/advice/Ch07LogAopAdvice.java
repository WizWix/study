package study.ch07_aop.student.advice;

import org.aspectj.lang.ProceedingJoinPoint;

// 공통 기능 클래스 - 보안, 로깅, 트랜잭션 등
@SuppressWarnings("unused")
public class Ch07LogAopAdvice {
  public Object loggerAop(ProceedingJoinPoint jp) throws Throwable {
    String signature = jp.getSignature().toShortString();
    System.out.println(signature + " start.");
    long st = System.nanoTime();
    try {
      return jp.proceed();
    } finally {
      long et = System.nanoTime();
      System.out.println(signature + " finished.");
      System.out.println(signature + " cost " + ((et - st) / 1_000_000.0) + " ms.");
    }
  }
}
