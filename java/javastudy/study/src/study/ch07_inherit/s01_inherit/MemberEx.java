package study.ch07_inherit.s01_inherit;

class Person {
  String name;
  int age = 5;

  // region Constructor

  public Person(final String name, final int age) {
    this.name = name;
    this.age = age;
  }

  public Person(final String name) { this.name = name; }

  public Person(final int age) { this.age = age; }

  public Person() {}

  // endregion Constructor

  public int doSomething(int a) {
    return (this.age * this.age) * 100;
  }
}

class Member extends Person {
  final int age = 7;
  final int id;

  // region Constructor

  public Member(final String name, final int age, final int id) {
    super(name, age);
    this.id = id;
  }

  public Member(final String name, final int id) {
    super(name);
    this.id = id;
  }

  public Member(final int age, final int id) {
    super(age);
    this.id = id;
  }

  public Member(final int id) {
    super();
    this.id = id;
  }

  // endregion Constructor

  public void printInfo() {
    System.out.printf("Member[name=%s][age=%s][id=%s]%n", this.name, this.age, this.id);
    // superclass object is automatically created when subclass object is created
    System.out.println("super.age = " + super.age);
    System.out.println("this.age = " + this.age);

    System.out.println("super.doSomething() = " + super.doSomething(10));
    System.out.println("this.doSomething() = " + this.doSomething(10));
  }

  public int doSomething(int a) {
    return (this.age + this.age) * 100;
  }
}

public class MemberEx {
  public static void main(String[] args) {
    Member m = new Member("홍길동", 1);
    m.printInfo();
  }
}
