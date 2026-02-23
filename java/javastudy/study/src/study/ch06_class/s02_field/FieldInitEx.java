package study.ch06_class.s02_field;

import java.util.Arrays;

public class FieldInitEx {
  public static void main(String[] args) {
    TX t = new TX();
    System.out.println(t);
  }
}

class TX {
  byte b;
  short s;
  int i;
  long l;
  boolean t;
  char c;
  float o;
  double d;
  int[] ar;
  String str;

  @Override
  public String toString() {
    return String.format("TX[byte=%s][short=%s][int=%s][long=%s][boolean=%s][char=%s][float=%s][double=%s][int[]=%s][String=%s]", b, s, i, l, t, c, o,
                         d, Arrays.toString(ar), str);
  }
}
