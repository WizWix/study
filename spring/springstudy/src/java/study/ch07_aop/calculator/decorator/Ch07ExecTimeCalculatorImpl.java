package study.ch07_aop.calculator.decorator;

public class Ch07ExecTimeCalculatorImpl implements Ch07Calculator {
  private final Ch07Calculator c;

  public Ch07ExecTimeCalculatorImpl(Ch07Calculator c) {
    this.c = c;
  }

  @Override
  public long factorial(long n) {
    long start = System.nanoTime();
    long r = c.factorial(n);
    long end = System.nanoTime();
    System.out.printf("%s.factorial(%d) 실행 시간: %f ms%n", c.getClass().getSimpleName(), n, (end - start) / 1_000_000.0);
    return r;
  }
}
