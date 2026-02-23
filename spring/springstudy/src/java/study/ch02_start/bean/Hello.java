package study.ch02_start.bean;

public class Hello implements IMyBean {
  @SuppressWarnings("SameReturnValue")
  public String hello() {
    return "안녕하세요~~";
  }

  public String hello(String name) {
    return name + ", 안녕하세요~~";
  }
}
