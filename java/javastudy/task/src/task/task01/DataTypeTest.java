package task.task01;

public class DataTypeTest {
  @SuppressWarnings("UnnecessaryUnicodeEscape")
  public static void main(String[] args) {
    final boolean var_boolean = true;
    final byte var_byte = 127;
    final char var_char1 = 66;
    final char var_char2 = 'A';
    final char var_char3 = '\u0041';
    final double var_double = 3.14;
    final float var_float = 3.14F;
    final int var_int = 100000;
    final long var_long = 1000000;
    final short var_short = 32767;

    System.out.println("var_boolean is " + var_boolean);
    System.out.println("var_byte is " + var_byte);
    System.out.println("var_short is " + var_short);
    System.out.println("var_char1 is " + var_char1);
    System.out.println("var_char2 is " + var_char2);
    System.out.println("var_char3 is " + var_char3);
    System.out.println("var_int is " + var_int);
    System.out.println("var_long is " + var_long);
    System.out.println("var_float is " + var_float);
    System.out.println("var_double is " + var_double);
  }
}
