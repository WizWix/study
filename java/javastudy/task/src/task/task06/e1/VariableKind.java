package task.task06.e1;

public class VariableKind {
  static int staticVar;
  int memVar;

  public static void main(String[] args) {
    int localVar;

    VariableKind vk = new VariableKind();

    System.out.println("vk.memVar = " + vk.memVar);
    // noinspection AccessStaticViaInstance
    System.out.println("vk.staticVar = " + vk.staticVar);
    System.out.println("VariableKind.staticVar = " + VariableKind.staticVar);
    System.out.println("staticVar = " + staticVar);

    VariableKind vk2 = new VariableKind();

    VariableKind.staticVar = 20;

    // noinspection AccessStaticViaInstance
    System.out.println("vk2.staticVar = " + vk2.staticVar);
  }
}
