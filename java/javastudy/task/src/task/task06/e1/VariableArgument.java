package task.task06.e1;

public class VariableArgument {
  public static void main(String[] args) {
    VariableArgument va = new VariableArgument();

    System.out.println("0: ");
    va.printInfo();
    System.out.println("1: ");
    va.printInfo("홍길동");
    System.out.println("2: ");
    va.printInfo("홍길동", "직업능력개발");
    System.out.println("3: ");
    va.printInfo("홍길동", "직업능력개발", "1억");
  }

  void printInfo(String... infos) {
    if (infos.length > 0) {
      for (String s : infos) System.out.println(s);
    } else {
      System.out.println("no args");
    }
  }
}
