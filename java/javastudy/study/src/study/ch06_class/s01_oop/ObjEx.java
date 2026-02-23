package study.ch06_class.s01_oop;

import helper.util.Color;
import lombok.Getter;
import lombok.Setter;

public class ObjEx {
  static double b = 2;

  static {
    System.out.println("ObjEx static initializer");
  }

  int a = 10;

  {
    System.out.println("ObjEx instance initializer");
  }

  public static void main(String[] args) {
    //    ObjEx o = new ObjEx();

    System.out.println(Color.cyan + "----------------" + Color.reset);

    Person p1 = new Person(20, "ㅁ");
    Person p2 = new Person(400);
    Person p3 = new Person("aaaaaaaa");
    Person p4 = new Person();
    System.out.println(p1);
    System.out.println(p2);
    System.out.println(p3);
    System.out.println(p4);
    System.out.println("----------------");
    p2.setAge(30);
    p2.setName("ㄴ");
    p1.person("ㅁㅁ", 2000);
    System.out.println(p1);
    System.out.println(p2);
    System.out.println(p3);
    System.out.println(p4);

    System.out.println(Color.cyan + "----------------" + Color.reset);

    ClassEx c1 = new ClassEx();
    ClassEx c2 = new ClassEx();
    c2.num1 = 100;
    System.out.println(c1);
    System.out.println(c2);

    System.out.println(Color.cyan + "----------------" + Color.reset);

    Student s1 = new Student();
    s1.age = 14;
    s1.name = "hong";
    Student s2 = new Student("ㅁ");
    Student s3 = new Student("hong", 15);
    System.out.println(s1);
    System.out.println(s2);
    System.out.println(s3);
  }

  public static double sub(int a, double b) { return a - b; }

  public double add(int a, double b) { return a + b; }
}

@Getter
@Setter
class Person {
  private int age;
  private String name;

  // if there is no ctor declared, this ctor will be created implicitly
  public Person() {}

  public Person(final String name) { this.name = name; }

  public Person(final int age, final String name) {
    this(age); // this.age = age; // this() must be at first line of ctor
    this.name = name;
  }

  public Person(final int age) { this.age = age; }

  // this is method, not constructor
  public void person(final String name, final int age) {
    this.age = age;
    this.name = name;
  }

  public String toString() { return String.format("Person[name=%s][age=%d]", this.name, this.age); }
}

class Student {
  public int age;
  public String name;

  public Student() { this("a", 999); }

  public Student(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public Student(String name) { this(name, 999); }

  @Override
  public String toString() { return String.format("Student[name=%s][age=%d]", this.name, this.age); }
}

