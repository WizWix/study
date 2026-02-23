package task.task07.e1;

class OverridingParent {
  void pMeth() {
    System.out.println("Parent Method");
  }
}

class OverridingChild extends OverridingParent {
  void pMeth() {
    System.out.println("Overriding Method");
  }
}

public class OverridingTest {
  public static void main(String[] args) {
    OverridingChild c = new OverridingChild();
    c.pMeth();
  }
}
