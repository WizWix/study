package task.task11.e1;

record Person(String name) {
}

public class HashCodeTest1 {
  @SuppressWarnings("StringOperationCanBeSimplified")
  public static void main(String[] args) {
    Person p1 = new Person("오라클자바");
    Person p2 = new Person("오라클자바");

    System.out.println("p1.toString(): " + p1);
    System.out.println("p2.toString(): " + p2);

    System.out.println("p1.hashCode(): " + p1.hashCode());
    System.out.println("p2.hashCode(): " + p2.hashCode());

    System.out.println(Integer.toHexString(p1.hashCode()));
    System.out.println(Integer.toHexString(p2.hashCode()));

    String s1 = new String("abc");
    String s2 = new String("abc");

    System.out.println("s1.hashCode(): " + s1.hashCode());
    System.out.println("s2.hashCode(): " + s2.hashCode());

    String s3 = new String("abc");
    String s4 = new String("def");

    System.out.println("s3.hashCode(): " + s3.hashCode());
    System.out.println("s4.hashCode(): " + s4.hashCode());
  }
}
