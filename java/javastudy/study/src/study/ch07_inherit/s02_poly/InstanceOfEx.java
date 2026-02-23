package study.ch07_inherit.s02_poly;

import helper.ext.StringExtension;
import lombok.experimental.ExtensionMethod;

class Parent2 {}

class Child2 extends Parent2 {}

@ExtensionMethod(StringExtension.class)
public class InstanceOfEx {
  public static void main(String[] args) {
    Parent2 p1 = new Child2();
    meth1(p1);
    meth2(p1);

    Parent2 p2 = new Parent2();
    meth1(p2);
    meth2(p2);
  }

  static void meth1(Parent2 p) {
    if (p instanceof Child2 c) System.out.println("meth1 - Converted to Child2");
    else System.out.println("meth1 - Failed to convert to Child2");
  }

  static void meth2(Parent2 p) {
    try {
      Child2 c = (Child2) p;
      System.out.println("meth2 - Converted to Child2");
    } catch (ClassCastException e) {
      System.err.println(e.toString().wrap(120));
    }
  }
}
