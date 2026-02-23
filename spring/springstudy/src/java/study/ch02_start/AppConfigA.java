package study.ch02_start;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import study.ch02_start.bean.Greeter;
import study.ch02_start.bean.Hello;

@Configuration
public class AppConfigA {
  @Bean
  public Greeter c02_greeter() {
    var g = new Greeter();
    g.setFormat("%s, 안녕하세요");
    return g;
  }

  @Bean
  public Hello c02_hello() {
    return new Hello();
  }
}
