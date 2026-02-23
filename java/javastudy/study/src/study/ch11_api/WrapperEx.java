package study.ch11_api;

import helper.ext.PrintStreamExtension;
import lombok.experimental.ExtensionMethod;

import static helper.util.Typeof.withType;

@ExtensionMethod(PrintStreamExtension.class)
public class WrapperEx {
  @SuppressWarnings({ "removal", "CachedNumberConstructorCall", "UnnecessaryBoxing", "UnnecessaryUnboxing",
                      "WrapperTypeMayBePrimitive", "ConstantValue"
  })
  public static void main(String[] args) {
    // These are deprecated method
    Integer i1 = new Integer(100);
    Integer i2 = new Integer("200");
    // This is recommended way
    Integer i3 = Integer.valueOf("300");

    // These are dumb
    int ii1 = i1.intValue();
    int ii2 = i2.intValue();
    int ii3 = i3.intValue();

    System.out.println(ii1, ii2, ii3);

    System.out.printSep();

    Integer i4 = 100;
    System.out.println("i4 value:", i4.intValue());

    int ii4 = i4;
    System.out.println("ii4 value:", ii4);

    int ii4r = i4 + 100;
    System.out.println("ii4r value:", ii4r);

    System.out.printSep();

    int v1 = Integer.parseInt("10");
    double v2 = Double.parseDouble("3.14");
    boolean v3 = Boolean.parseBoolean("true");
    System.out.println(v1, v2, v3);

    System.out.printSep();

    Integer ic1 = 300;
    Integer ic2 = 300;
    System.out.println(ic1, ic2);
    // noinspection NumberEquality
    System.out.println("== :", (ic1 == ic2));
    System.out.println("(Unboxed)== :", (ic1.intValue() == ic2.intValue()));
    System.out.println("equals() :", ic1.equals(ic2));

    Integer ic3 = 10;
    Integer ic4 = 10;
    System.out.println(ic3, ic4);
    // noinspection NumberEquality
    System.out.println("== :", (ic3 == ic4));
    System.out.println("(Unboxed)== :", (ic3.intValue() == ic4.intValue()));
    System.out.println("equals() :", ic3.equals(ic4));

    System.out.printSep();

    System.out.println(withType(Character.MIN_VALUE) + (int) Character.MIN_VALUE);
    System.out.println(withType(Character.MAX_VALUE) + (int) Character.MAX_VALUE);

    Character c1 = Character.valueOf('가');
    Character c2 = Character.valueOf('힣');

    System.out.println(withType(c1) + (int) c1);
    System.out.println(withType(c2) + (int) c2);
  }
}
