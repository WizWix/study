package study.ch07_inherit.s01_inherit;

class Parent1 {
  public final String name;

  public Parent1() {
    this("홍길동");
    System.out.println("Parent1() call");
  }

  public Parent1(final String name) {
    this.name = name;
    System.out.println("Parent1(String) call");
  }

  public String toString() {
    System.out.println("Parent1 toString()");
    return String.format("Parent1[name=%s]", name);
  }
}

class Child1 extends Parent1 {
  String nation;
  int studentNo;

  public Child1() {
    this("홍길동");
    System.out.println("Child1() call");
  }

  public Child1(final String name) {
    super(name);
    System.out.println("Child1(String) call");
  }

  public Child1(final String name, final int studentNo) {
    super(name);
    this.studentNo = studentNo;
    System.out.println("Child1(String, int) call");
  }

  public Child1(final String name, final String nation, final int studentNo) {
    this(name, nation);
    this.nation = nation;
    this.studentNo = studentNo;
    System.out.println("Child1(String, String, int) call");
  }

  public Child1(final String name, final String nation) {
    super(name);
    this.nation = nation;
    System.out.println("Child1(String, String) call");
  }

  public String toString() {
    System.out.println("Child1 toString()");
    return String.format("Child1[name=%s][studentNo=%s]", name, studentNo);
  }
}

public class QuizEx {
  public static void main(String[] args) {
    Child1 c = new Child1();
    // Ctor is executed from the 'deepest'
    c.studentNo = 20;
    System.out.println(c);

    System.out.println("----------------");

    Child1 c2 = new Child1("ㅎ");
    System.out.println(c2);

    System.out.println("----------------");

    Child1 c3 = new Child1("a", "k");
    System.out.println(c3);

    System.out.println("----------------");

    Child1 c4 = new Child1("1", "2", 3);
    System.out.println(c4);
  }
}
