package study.ch02_var_type.s03_casting;

import helper.util.Typeof;

import java.util.ArrayList;

@SuppressWarnings("ConstantValue")
public class ParsingEx {

  public static void main(String[] args) {
    final boolean v1 = Boolean.parseBoolean("true");
    final byte v2 = Byte.parseByte("127");
    final int v3 = Integer.parseInt("258");
    final byte v4 = Byte.parseByte("10");
    final int v5 = Integer.parseInt("1000");

    final ArrayList<Object> lst = new ArrayList<>();
    lst.add(Typeof.withType(v1));
    lst.add(Typeof.withType(v2 * 10));
    lst.add(Typeof.withType(v3 + 20));
    lst.add(Typeof.withType(v4));
    lst.add(Typeof.withType(v5));

    for (final Object o : lst)
      System.out.printf("%s ", o);
    System.out.println();
  }
}
