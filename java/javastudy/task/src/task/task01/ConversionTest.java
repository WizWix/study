package task.task01;

import helper.util.Typeof;

public class ConversionTest {
  @SuppressWarnings({ "UnnecessaryLocalVariable" })
  public static void main(String[] args) {
    // byte -> int
    final byte var_byte1 = 10;
    final int var_int1 = var_byte1;
    //    System.out.println("var_int1 = " + var_int1);
    System.out.println("var_int1 = " + Typeof.withType(var_int1));

    // int -> byte
    final int var_int2 = 100;
    final byte var_byte2 = (byte) var_int2;
    System.out.println("var_byte2 = " + Typeof.withType(var_byte2));

    // short -> char
    final short var_short1 = 200;
    final char var_char1 = (char) var_short1;
    System.out.println("var_char1 = " + Typeof.withType(var_char1));

    // byte + byte (= int) -> byte
    final byte var_byte3 = 20;
    final byte var_byte4 = 40;
    final byte var_result1 = (byte) (var_byte3 + var_byte4);
    System.out.println("var_result1 = " + Typeof.withType(var_result1));

    // char -> int
    final char var_char2 = 'A';
    final int var_int_result1 = var_char2;
    System.out.println("var_int_result1 = " + Typeof.withType(var_int_result1));

    // int + long = long
    final int var_int3 = 100;
    final long var_long1 = 100;
    final long var_long_result1 = var_int3 + var_long1;
    System.out.println("var_long_result1 = " + Typeof.withType(var_long_result1));

    // long + float = float
    final long var_long2 = 100;
    final float var_float1 = 3.14F;
    final float var_float_result1 = var_long2 + var_float1;
    System.out.println("var_float_result1 = " + Typeof.withType(var_float_result1));

    // float + double = double
    final float var_float2 = 3.33F;
    final double var_double3 = 4.22;
    final double var_long_result2 = var_float2 + var_double3;
    System.out.println("var_long_result2 = " + Typeof.withType(var_long_result2));
  }
}
