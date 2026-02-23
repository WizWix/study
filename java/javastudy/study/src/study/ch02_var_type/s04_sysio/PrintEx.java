package study.ch02_var_type.s04_sysio;

public class PrintEx {
  public static void main(String[] args) {
    System.out.printf("이름: %-10s | 나이: %10d%n", "홍길동", 20);
    System.out.println(System.currentTimeMillis());

  }
}
