package study.ch06_lifecycle.message;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import study.ch06_lifecycle.message.bean.C06_MessageBean;
import study.ch06_lifecycle.message.bean.C06_MessageBeanImpl;

@Configuration
public class C06_AppContext {
  @Bean
  public C06_MessageBean ch06_msgBean() {
    var b = new C06_MessageBeanImpl();
    b.setName("홍길동");
    b.setGreeting("안녕하세요, ");
    return b;
  }
}
