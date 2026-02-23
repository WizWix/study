package task.task07.e1;

class Parent {
  final int pVar = 10;

  void pMeth() {
    System.out.println("Parent Method");
  }
}

class Child extends Parent {
  final int cVar = 20;

  void cMeth() {
    System.out.println("Child Method");
  }
}

public class ExtendsTest {
  public static void main(String[] args) {
    Child c = new Child();
    System.out.println("c.pVar = " + c.pVar);
    System.out.println("c.cVar = " + c.cVar);
    c.pMeth();
    c.cMeth();
  }
}
