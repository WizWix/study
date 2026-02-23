package project.proj01;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Employee {
  private int id;
  private String name;
  private int salary;
  private int deptNo;
}
