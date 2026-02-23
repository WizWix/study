package study.ch07_inherit.s02_poly;

import helper.util.Typeof;

class ArrMeth {
  public void sleep() {
    System.out.println("Sleep");
  }

  public void showSleep() {
    System.out.println("Show Sleep");
  }
}

class ArrMethIA extends ArrMeth {
  @Override
  public void sleep() {
    System.out.println("Sleep A");
  }

  @Override
  public void showSleep() {
    System.out.println("Show Sleep A");
  }
}

class ArrMethIB extends ArrMeth {
  @Override
  public void sleep() {
    System.out.println("Sleep B");
  }

  @Override
  public void showSleep() {
    System.out.println("Show Sleep B");
  }
}

public class ArrayEx {
  public static void main(String[] args) {
    int[] ai = new int[2];
    String[] as = { "hong1", "hong2" };
    ArrMeth[] arr = { new ArrMethIA(), new ArrMethIB() };

    System.out.println("int[]");
    for (int i : ai) System.out.printf("%s ", i);
    System.out.println();
    System.out.println("String[]");
    for (String s : as) System.out.printf("%s ", s);
    System.out.println();
    System.out.println("ArrMeth[]");
    for (ArrMeth a : arr) System.out.printf("%s ", Typeof.withType(a));
    System.out.println();
  }
}
