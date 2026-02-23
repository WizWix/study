package sb.sbs.study.sample.jdbc;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Profile("ch02")
class JDBCConManagerRunner implements ApplicationRunner {
  private final JDBCConManager cm;

  @Override
  public void run(ApplicationArguments args) throws Exception {
    System.out.println("==== Printing USERS table ====");
    cm.printUsers();
    System.out.println("==== Printing BOARD table ====");
    cm.printBoards();
    System.out.println("==== Printing table END ====");
  }
}
