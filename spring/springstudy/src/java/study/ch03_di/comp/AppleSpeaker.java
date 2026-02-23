package study.ch03_di.comp;

import org.springframework.stereotype.Component;

@Component("c03_applespeaker")
public class AppleSpeaker implements Speaker {
  public AppleSpeaker() {
//    System.out.println("> AppleSpeaker CTOR"); // teporarily disable
  }

  @Override
  public void volumeUp() {
    System.out.println("> AppleSpeaker volumeUp");
  }

  @Override
  public void volumeDown() {
    System.out.println("> AppleSpeaker volumeDown");
  }
}
