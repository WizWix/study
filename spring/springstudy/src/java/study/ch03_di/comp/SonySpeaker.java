package study.ch03_di.comp;

import org.springframework.stereotype.Component;

@Component("c03_sonyspeaker")
public class SonySpeaker implements Speaker {
  public SonySpeaker() {
//    System.out.println("> SonySpeaker CTOR"); // teporarily disable
  }

  @Override
  public void volumeUp() {
    System.out.println("> SonySpeaker volumeUp");
  }

  @Override
  public void volumeDown() {
    System.out.println("> SonySpeaker volumeDown");
  }
}
