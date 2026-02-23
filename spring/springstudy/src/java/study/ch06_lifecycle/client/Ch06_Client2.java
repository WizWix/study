package study.ch06_lifecycle.client;

import lombok.Setter;

@Setter
public class Ch06_Client2 {
  private String host;

  public void connect() {
//    System.out.println("Client2 connect");
  }

  public void send() {
//    System.out.println("Client2 send to " + host);
  }

  public void close() {
//    System.out.println("Client2 close");
  }
}
