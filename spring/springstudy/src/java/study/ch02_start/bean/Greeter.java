package study.ch02_start.bean;

import lombok.Setter;

@Setter
public class Greeter implements IMyBean {
  private String format;

  /// Hello!
  public String greet(String name) {
    return String.format(format, name);
  }

  @Override
  public String hello(String name) {
    return greet(name);
  }
}
