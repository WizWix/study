package study.ch06_lifecycle.client;

import lombok.Setter;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

@Setter
public class Ch06_Client implements InitializingBean, DisposableBean {
  private String host;

  @Override
  public void afterPropertiesSet() {
    System.out.println("Client afterPropertiesSet");
  }

  public void send() {
    System.out.println("Client send to " + host);
  }

  @Override
  public void destroy() {
    System.out.println("Client destroy");
  }
}
