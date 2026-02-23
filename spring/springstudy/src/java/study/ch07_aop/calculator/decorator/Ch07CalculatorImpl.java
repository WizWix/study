package study.ch07_aop.calculator.decorator;

public class Ch07CalculatorImpl implements Ch07Calculator {
  @Override
  public long factorial(long n) {
    long r = 1;
    for (long i = 1; i <= n; i++) r *= i;
    return r;
  }
}
