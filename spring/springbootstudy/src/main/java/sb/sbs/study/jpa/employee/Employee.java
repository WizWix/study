package sb.sbs.study.jpa.employee;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sc03_employee")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
  @Id
  //@GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "empno")
  private Long id;
  @Column
  private String job;
  @Column(name = "ename", length = 50)
  private String name;
}
