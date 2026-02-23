package task.task06;

import org.jetbrains.annotations.NotNull;

public class Employee implements Comparable<Employee> {
  public int id;
  public String name;
  public int salary;
  public int deptno;

  public Employee(int id, String name, int salary, int deptno) {
    this.id = id;
    this.name = name;
    this.salary = salary;
    this.deptno = deptno;
  }

  @Override
  public int compareTo(@NotNull Employee o) { return Integer.compare(this.id, o.id); }
}
