package study.ch06_lifecycle.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class Ch06_ClientAppContext {
  @Bean
  @Scope("prototype")
  public Ch06_Client ch06_client() {
    var c = new Ch06_Client();
    c.setHost("HOST");
    return c;
  }

  @Bean(initMethod = "connect", destroyMethod = "close")
  @Scope("singleton")
  public Ch06_Client2 ch06_client2() {
    var c = new Ch06_Client2();
    c.setHost("HOST");
    return c;
  }
}
