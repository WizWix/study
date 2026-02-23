package task.task06.e2;

public class StaticMethod {
  static int statVar;
  int memVar;

  public static void main(String[] args) {
    StaticMethod s = new StaticMethod();
    s.memMeth1();
    StaticMethod.statMeth2();
    statMeth2();
    int local = statVar;
  }

  void memMeth1() {
    int local = memVar;
    local = statVar;
    statMeth1();
    memMeth2();
    System.out.println("memMeth1");
  }

  static void statMeth1() {
    StaticMethod s = new StaticMethod();

    int local = s.memVar;
    s.memMeth2();
    statMeth2();
    System.out.println("staticMeth1");
  }

  void memMeth2() {
    System.out.println("memMeth2");
  }

  static void statMeth2() {
    System.out.println("staticMeth2");
  }
}
