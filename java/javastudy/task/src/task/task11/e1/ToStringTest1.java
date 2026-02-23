package task.task11.e1;

record Student3(String name, int num) {

  @Override
  public String toString() { return "이름: %s, 번호: %d".formatted(name, num); }
}

public class ToStringTest1 {
  public static void main(String[] args) {
    Student3 s1 = new Student3("유성룡", 1);
    Student3 s2 = new Student3("이순신", 2);

    System.out.println(s1);
    System.out.println(s2);
  }
}
