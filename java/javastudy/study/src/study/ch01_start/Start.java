package study.ch01_start;

import helper.util.Typeof;

public class Start {
  public static void main(String[] args) {
    TX t = new TX();
    System.out.println("new TX().a = " + t.a);
    t.add(20, 5.0);
    System.out.println("TX.b = " + TX.b);
    TX.sub(100, 200.0);
    System.out.println("############");
    // Typeof Test
    int a = 10;
    @SuppressWarnings("UnnecessaryBoxing")
    Integer b = Integer.valueOf(10);
    System.out.println(a + " " + Typeof.of(a) + " " + Typeof.withType(a));
    System.out.println(b + " " + Typeof.of(b) + " " + Typeof.withType(b));
  }
}
