package study.ch02_var_type.s03_casting;

import helper.util.Typeof;

public class CastingEx {
  public static void main(String[] args) {
    // 자동 형변환: 작은 타입 -> 큰 타입 (자동 변환)
    final long a = 312; // int(default) -> long
    final double b = 0.312F; // float -> double
    final int c = 'A'; // char -> int
    System.out.println(a + " | " + b + " | " + c);

    // 강제 형변환: 큰 타입 -> 작은 타입 (데이터 손실 발생)
    final long d = 51200000000000000L;
    final int e = (int) d;
    System.out.println(e);

    // 연산 시 자동 형변환: 더 큰 타입으로 변환
    final float f = 3.12F;
    final double g = 6.11D;
    final var h = f + g;
    System.out.println(Typeof.of(h));

    // 문자열 자동 형변환
    final String i = 1 + 2 + "3"; // 33
    System.out.println(i + 2); // 332
    System.out.println(2 + i); // 233
    final String j = "1" + 2 + 3; // 123
    System.out.println(j);

    // 문자열 -> 원시형 강제 형변환: <PrimitiveWrapperClass>.parse<Primitive>()
    final String k = "100";
    final int ki = Integer.parseInt(k);
    final double kd = Double.parseDouble(k);
    System.out.println("ki: " + Typeof.withType(ki) + " | kd: " + Typeof.withType(kd));

    // 원시형 -> 문자열: String.valueOf()
    final String l = String.valueOf(10);
    System.out.println(l);
  }
}
