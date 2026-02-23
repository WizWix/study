package task.task11.e1;

import helper.ext.ObjectExtension;

record Student1(String name, int num) {

  @Override
  public String toString() { return ObjectExtension.toSimpleString(this); }
}

record Student2(String name, int num) {

  @Override
  public boolean equals(final Object o) {
    if (o instanceof Student2(String name1, int num1)) return num == num1 && name.equals(name1);
    return false;
  }

  @Override
  public String toString() { return ObjectExtension.toSimpleString(this); }
}

public class EqualsTest1 {
  public static void main(String[] args) {
    Student1 s1 = new Student1("홍길동", 1);
    Student1 s2 = new Student1("홍길동", 1);

    System.out.println(s1 + " " + s2);
    System.out.println("s1 == s2 : " + (s1 == s2));
    System.out.println("s1 equals s2 : " + s1.equals(s2));

    System.out.println("====================");

    Student2 s3 = new Student2("홍길동", 1);
    Student2 s4 = new Student2("홍길동", 1);

    System.out.println(s3 + " " + s4);
    System.out.println("s3 == s2 : " + (s3 == s4));
    System.out.println("s3 equals s2 : " + s3.equals(s4));
  }
}
