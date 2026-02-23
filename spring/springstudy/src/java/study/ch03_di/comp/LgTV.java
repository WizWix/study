package study.ch03_di.comp;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Getter
@Component("c03_lgtv")
public class LgTV implements TV {
  private final Speaker speaker;

  public LgTV(@Qualifier("c03_sonyspeaker") Speaker speaker) {
//    System.out.println("> LGTV CTOR"); // teporarily disable
    this.speaker = speaker;
  }

  @Override
  public void powerOn() {
    System.out.println("> LGTV powerOn");
  }

  @Override
  public void powerOff() {
    System.out.println("> LGTV powerOff");
  }

  @Override
  public void volumeUp() {
    System.out.println("> LGTV volumeUp");
    speaker.volumeUp();
  }

  @Override
  public void volumeDown() {
    System.out.println("> LGTV volumeDown");
    speaker.volumeDown();
  }
}
