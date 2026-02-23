package sb.sbs.study.jpa.employee;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService implements IEmployeeService {
  private final IEmployeeRepository repo;

  public EmployeeService(IEmployeeRepository repo) {
    this.repo = repo;
  }

  @Override
  public List<Employee> select() {
    return repo.findAll();
  }
}
