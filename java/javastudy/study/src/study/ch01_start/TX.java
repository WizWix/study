package study.ch01_start;

import lombok.Getter;
import lombok.Setter;

@SuppressWarnings("SameParameterValue")
@Getter
@Setter
public class TX {
  static final double b = 2.5;
  final float a = 10.5F;
  private int x = 0;

  public static void sub(int a, double b) { System.out.println(a - b); }

  public void add(int a, double b) { System.out.println(a + b); }
}

class TX2 {
  public static double add(double a, double b) { return a + b; }

  public double sub(double a, double b) { return a - b; }
}
