package study.ch02_start;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import study.ch02_start.bean.Student;

import java.util.ArrayList;
import java.util.List;

@Configuration
@ImportResource("classpath:study/ch02/student.xml")
public class AppConfigB {
  @Bean
  public Student c02_studentA() {
    var s = new Student("홍길동", 22, new ArrayList<>(List.of("수영", "요리")));
    s.setHeight(187);
    s.setWeight(84);
    return s;
  }
  // 'student2' is defined in XML (@ImportResource)
}
