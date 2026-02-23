package task.task07.e1;

// PS. setting 'final' to fields would mess up the code :(
class Sawon {
  String name = "홍길동";
  String depart;
  int salary;

  public Sawon(final String name, final String depart, final int salary) {
    this.name = name;
    this.depart = depart;
    this.salary = salary;
  }

  public Sawon() {}

  String displayInfo() { return String.format("이름: %s | 부서: %s | 연봉: %s", name, depart, salary); }
}

class Sales extends Sawon {
  String name = "샤이니";
  int commition;

  public Sales() { super(); }

  public Sales(final String name, final String depart, final int salary) { super(name, depart, salary); }

  public Sales(final String name, final String depart, final int salary, final int commition) {
    super(name, depart, salary);
    this.name = name;
    this.commition = commition;
  }

  String displayInfo() {
    return String.format("%s | 수당: %s", super.displayInfo(), commition);
  }

  String displayInfoLocal() {
    String name = "이정";
    return name;
  }

  String displayInfoThis() {
    String name = "이정";
    return this.name;
  }

  String displayInfoSuper() {
    String name = "이정";
    return super.name;
  }
}

public class SuperTest {
  public static void main(String[] args) {
    Sales l1 = new Sales();
    System.out.println(l1.displayInfo());

    Sales l2 = new Sales("홍길동", "영업부", 10000000, 700000);
    System.out.println(l2.displayInfo());

    Sales l3 = new Sales(null, "영업부", 100);
    System.out.println(l3.displayInfo());

    Sales l4 = new Sales();
    System.out.println(l4.displayInfoLocal());
    System.out.println(l4.displayInfoThis());
    System.out.println(l4.displayInfoSuper());
  }
}
