package study.ch05_comp_scan.member1.printer;

import org.springframework.stereotype.Component;

@Component
public class MC05A_VersionPrinter {
  private final int major;
  private final int minor;

  public MC05A_VersionPrinter() {
    this(1, 0);
  }

  public MC05A_VersionPrinter(int major, int minor) {
    this.major = major;
    this.minor = minor;
  }

  public void print() {
    System.out.println("v" + major + "." + minor);
  }
}
