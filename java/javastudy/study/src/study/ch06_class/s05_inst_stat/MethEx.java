package study.ch06_class.s05_inst_stat;

import helper.util.Typeof;

import java.util.Arrays;

public class MethEx {
  static final double d = 20.0;
  final String[] s = { "h1", "h2", "h3" };
  final int i = 10;

  public static void main(String[] args) {
    MethEx m = new MethEx();
    m.main2(args);
  }

  public void main2(String... t) {
    System.out.println(Arrays.toString(t));
    System.out.println("----------------");
    System.out.println(MethEx.d);
    System.out.println("----------------");
    System.out.println(Typeof.withType(s));
    for (String str : s) System.out.print(str + " ");
    System.out.println();
    System.out.println(i);
  }
}
