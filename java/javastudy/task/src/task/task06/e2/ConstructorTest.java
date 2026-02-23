package task.task06.e2;

class Person {
  String name;
  int age;
  int height;
  int weight;

  public Person(final String name) { this.name = name; }

  public Person(final int age) { this.age = age; }

  public Person() {}

  @Override
  public String toString() {
    return String.format("Person[name=%s][age=%s][height=%s][weight=%s]", this.name, this.age, this.height, this.weight);
  }
}

public class ConstructorTest {
  public static void main(String[] args) {
    Person p1 = new Person();
    System.out.println(p1);
    Person p2 = new Person(30);
    System.out.println(p2);
    Person p3 = new Person("Gordon");
    System.out.println(p3);
  }
}
