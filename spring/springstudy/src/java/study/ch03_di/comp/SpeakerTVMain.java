package study.ch03_di.comp;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class SpeakerTVMain {
  public static void main(String[] args) {
    AbstractApplicationContext ctx = new GenericXmlApplicationContext("study/ch03/tv.xml");
    System.out.println("[tv.xml loaded]");
    TV tv = (TV) ctx.getBean("c03_lgtv");
    System.out.println("[tv bean got]");
    tv.powerOn();
    tv.volumeUp();
    tv.powerOff();
    System.out.println("[tv done]");


    Speaker s1 = (Speaker) ctx.getBean("c03_sonyspeaker");
    System.out.println("[sonyspeaker bean got]");
    s1.volumeDown();
    s1.volumeUp();
    System.out.println("[sonyspeaker done]");
  }
}
