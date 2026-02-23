package study.ch07_inherit.s02_poly;

import helper.util.Typeof;

class A {}

class AB extends A {}

class AC extends A {}

class ABD extends AB {}

class ACE extends AC {}

public class PromEx {
  public static void main(String[] args) {
    byte a1 = 10;
    short b1 = 22;
    int c1 = 330;
    long d1 = 4400;

    long p1 = a1; // promotion (small -> big): automatic

    byte p2 = (byte) d1; // casting (big -> small): forced

    System.out.println(p1);
    System.out.println(p2);

    System.out.println("--------------------");

    AB b = new AB();
    AC c = new AC();
    ABD d = new ABD();
    ACE e = new ACE();

    A ab1 = b;
    A ac2 = c;
    A ad2 = d;
    A ae2 = e;

    AB abd1 = d;
    AC ace1 = e;

    //    AB abe1 = e;
    //    AC acd1 = d;

    System.out.println(Typeof.withType(b));
    System.out.println(Typeof.withType(c));
    System.out.println(Typeof.withType(d));
    System.out.println(Typeof.withType(e));
  }
}
