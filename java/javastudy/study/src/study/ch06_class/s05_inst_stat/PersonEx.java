package study.ch06_class.s05_inst_stat;

public class PersonEx {
  public static void main(String[] args) {
    Person p1 = new Person("홍길동", "12345");
    System.out.println(p1);

    //    p1.nation = "en-us"; // 'nation' field is final
    p1.name = "a";
    //    p1.ssn = "456789"; // 'ssn' field is final

    System.out.println(p1);
  }
}

class Person {
  final String nation = "ko-kr";
  final String ssn;
  String name;

  public Person(final String name, final String ssn) {
    this.name = name;
    this.ssn = ssn;
  }

  public String toString() {
    return String.format("Person[nation=%s][name=%s][ssn=%s]", this.nation, this.name, this.ssn);
  }
}
