package study.ch07_aop.calculator.decorator;

public class Ch07CalculatorMain {
  public static void main(String[] args) {
    var c1 = new Ch07ExecTimeCalculatorImpl(new Ch07CalculatorImpl());
    System.out.println(c1.factorial(20));
    var c2 = new Ch07ExecTimeCalculatorImpl(new Ch07CalculatorImpl());
    System.out.println(c2.factorial(20));
  }
}
