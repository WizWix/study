package study.ch07_inherit.s03_abs;

// 추상 클래스
abstract class AbsBasic {
  // 인스턴스 변수
  int num = 3;

  // 기본 생성자
  public AbsBasic() {}

  // 생성자
  public AbsBasic(final int num) { this.num = num; }

  // 일반 인스턴스 메소드
  public void meth1() { System.out.println("AbsBasic meth1() - " + num); }

  // 추상 메소드
  public abstract void meth2();
}

class AbsBasicA extends AbsBasic {
  // 생성자 (추상 클래스 사용에 반드시 필요함)
  public AbsBasicA() {
    super();
    this.num = 100;
  }

  public AbsBasicA(final int i) { super(i); }

  // 추상 메소드 구현
  @Override
  public void meth2() {
    System.out.println("AbsBasicA meth2() - " + num);
  }

  // 일반 메소드
  public void meth3() {
    System.out.println("AbsBasicA meth3() - " + num);
  }
}

// 일반 클래스
public class AbsBasicEx {
  public static void main(String[] args) {
    AbsBasic a = new AbsBasicA(1);
    a.meth1();
    a.meth2();
    //    a.meth3(); // Not available because 'a' is 'AbsBasic', not 'AbsBasicA'

    System.out.println("----------------");

    AbsBasic b = new AbsBasicA();
    b.meth1();
    b.meth2();

    System.out.println("----------------");

    AbsBasicA c = new AbsBasicA(10000);
    c.meth1();
    c.meth2();
    c.meth3();
  }
}
