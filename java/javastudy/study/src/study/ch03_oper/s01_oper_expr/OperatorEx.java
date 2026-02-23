package study.ch03_oper.s01_oper_expr;

/// # Operator Type
/// | 종류 | 연산자 | 피연산자 수 | 산술값 | 기능 |
/// |:-:|:-:|:-:|:-:|:-:|
/// | 산술 | `+`, `-`, `*`, `/`, `%` | 이항 | 숫자 | 사칙연산 및 나머지 계산 |
/// | 부호 | `+`, `-` | 단항 | 숫자 | 음수, 양수 부호 |
/// | 문자열 | `+` | 이항 | 문자열 | 두 문자열 연결 |
/// | 대입 | `=`, `+=`, `-=`, `*=`, `/=`, `%=` | 이항 | 다양 | 우변 값을 좌변 변수에 대입 |
/// | 증감 | `++`, `--` | 단항 | 숫자 | 우변 값 1만큼 증가/감소 |
/// | 비교 | `==`, `!=`, `>`, `<`, `>=`, `<=`, `instanceof` | 이항 | boolean | 두 값 비교 |
/// | 논리 | `!`, `&`, `\|`, `&&`, `\|\|` | 단항(`!`), 이항 | boolean | 논리 부정, 논리곱, 논리합 |
/// | 조건 | `(조건식) ? A : B` | 삼항 | 다양 | 조건식이 참일시 A, 거짓일시 B |
public class OperatorEx {
  public static void main(String[] args) {
    final int var1 = 1;
    final int var2 = 3;
    final int var3 = 2;
    final int result1 = var1 + var2 * var3; // 1 + (3 * 2)
    final int result2 = (var1 + var2) * var3; // (1 + 3) * 2
    System.out.printf("var1 = %d, var2 = %d, var3 = %d%n", var1, var2, var3);
    System.out.printf("var1 + var2 * var3 = %d,  (var1 + var2) * var3 = %d%n", result1, result2);
  }
}
