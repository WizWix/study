package task.task01.member.printer;

import lombok.Setter;

@Setter
public class MT01_VersionPrinter {
  private int major;
  private int minor;

  public void print() {
    System.out.println("v" + major + "." + minor);
  }
}
