package task.task07.e1;

class Super {
  final int x = 90;

  void supMeth() {
    System.out.println("Super Method");
  }
}

class Sub extends Super {
  final int y = 10;

  void subMeth() {
    System.out.println("Sub Method");
  }

  @Override
  void supMeth() {
    System.out.println("Overridden Super Method");
  }
}

class SSub extends Sub {
  final int z = 20;

  void ssubMeth() {
    System.out.println("Sub Sub Method");
  }

  @Override
  void supMeth() {
    System.out.println("Overridden Overridden Super Method");
  }
}

public class ExtendsText2 {
  public static void main(String[] args) {
    SSub s = new SSub();
    System.out.println("s.x = " + s.x);
    System.out.println("s.y = " + s.y);
    System.out.println("s.z = " + s.z);
    s.supMeth();
    s.subMeth();
    s.ssubMeth();
  }
}
