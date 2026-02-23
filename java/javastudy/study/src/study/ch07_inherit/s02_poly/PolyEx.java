package study.ch07_inherit.s02_poly;

class Employee {
  public void taxRate() {
    if (this instanceof Manager m) {
      System.out.println("Manager TaxRate");
    } else if (this instanceof Engineer g) {
      System.out.println("Engineer TaxRate");
    } else {
      // 'this' is always Employee
      System.out.println("Employee TaxRate");
    }
  }

  public void taxRate(Employee e) {
    if (e instanceof Manager m) {
      System.out.println("Manager TaxRate");
    } else if (e instanceof Engineer g) {
      System.out.println("Engineer TaxRate");
    } else {
      // 'this' is always Employee
      System.out.println("Employee TaxRate");
    }
  }
}

class Manager extends Employee {}

class Engineer extends Employee {}

public class PolyEx {
  @SuppressWarnings("CastCanBeRemovedNarrowingVariableType")
  public static void main(String[] args) {
    Employee e1 = new Employee();
    Manager m1 = new Manager();
    Engineer g1 = new Engineer();

    e1.taxRate();
    m1.taxRate();
    g1.taxRate();

    System.out.println("--------------------");

    Employee e2 = new Employee();
    Employee m2 = new Manager();
    Employee g2 = new Engineer();

    e2.taxRate();
    m2.taxRate();
    g2.taxRate();

    System.out.println("--------------------");

    // noinspection UnnecessaryLocalVariable
    Employee e3 = e2;
    Manager m3 = (Manager) m2;
    Engineer g3 = (Engineer) g2;

    e3.taxRate();
    m3.taxRate();
    g3.taxRate();

    System.out.println("--------------------");

    e3.taxRate(m3);
    e3.taxRate(g3);
  }
}
