package study.ch03_di.member2.printer;

import lombok.Setter;

@Setter
public class MC03B_VersionPrinter {
  private int major;
  private int minor;

  public void print() {
    System.out.println("v" + major + "." + minor);
  }
}
