package study.ch04_dai.member1.printer;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class MC04A_VersionPrinter {
  private final int major;
  private final int minor;

  public void print() {
    System.out.println("v" + major + "." + minor);
  }
}
