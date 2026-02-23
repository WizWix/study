package study.ch02_var_type.s02_types;

import java.math.BigDecimal;

public class VarTypeEx {
  public static void main(String[] args) {
    /*
     * Primitive Type ├ Integer Type: byte (1 byte, -128 ~ 127), short (2 byte,
     * -32768 ~ 32767), int (4 byte), long (8 byte) ├ Floating Point Type: float (4
     * byte), double (8 byte) └ Other: boolean, char (2 unsigned byte, 0 ~ 65535)
     * Reference Type └ Array, Enum, String ...
     */

    // byte
    System.out.println("#### BYTE ####");
    final byte y1 = -128;
    final byte y2 = -30;
    final byte y3 = 0;
    final byte y4 = 30;
    final byte y5 = 127;
    final byte y6 = (byte) 128; // Narrowing Casting
    System.out.println(
        "byte1: " + y1 + ", byte2: " + y2 + ", byte3: " + y3 + ", byte4: " + y4 + ", byte5: " + y5 + ", byte6: " + y6);

    // short
    System.out.println("#### SHORT ####");
    final short h1 = 0;
    System.out.println("short1: " + h1);

    // int (default integer type)
    System.out.println("#### INT ####");
    final int i1 = 0b1011; // 11
    // noinspection OctalInteger
    final int i2 = 0206; // 134
    final int i3 = 365; // 365
    final int i4 = 0xB3; // 179
    System.out.println("int1: " + i1 + ", int2: " + i2 + ", int3: " + i3 + ", int4: " + i4);

    // long
    System.out.println("#### LONG ####");
    final long l1 = 10;
    final long l2 = 20L;
    final long l3 = 2147483648L;
    final int l3i = (int) 2147483648L; // > 2147483647, overflowing
    System.out.println("long1: " + l1 + ", long2: " + l2 + ", long3: " + l3 + ", (int)long3: " + l3i);

    // float
    System.out.println("#### FLOAT ####");
    final float f1 = 12.34F;
    System.out.println("float1: " + f1);
    final float fd2 = 0.12345678901234567890F;
    final double fd3 = 0.12345678901234567890D;
    System.out.println("float: " + fd2 + ", double: " + fd3);

    // double (default floating point type)
    System.out.println("#### DOUBLE ####");
    final double d1 = 12.34;
    final double d2 = 11.23D;
    final double d3 = 3e10;
    final double d4 = 2e-10;
    System.out.println(
        "double1: " + d1 + ", double2: " + d2 + ", double3: " + new BigDecimal(d3).toPlainString() + ", double4: "
            + new BigDecimal(
            d4).toPlainString());

    // boolean
    System.out.println("#### BOOLEAN ####");
    final boolean b1 = true;
    final boolean b2 = false;
    //    boolean b3 = (boolean) "false"; // Cannot cast 'String' to 'boolean'
    final String b1s = String.valueOf(b1);
    System.out.println("boolean1: " + b1 + ", boolean2: " + b2 + ", (String)boolean1: " + b1s);

    // char
    System.out.println("#### CHAR ####");
    final char c1 = 'a'; // 97
    // noinspection UnnecessaryLocalVariable
    final int c1i = c1;
    final int c2i = 44032;
    final char c2 = (char) c2i; // 가
    System.out.println("char1: " + c1 + ", (int)char1: " + c1i + ", char2: " + c2 + ", (int)char2: " + c2i);
    final char c3 = 65535;
    System.out.printf("(char)65535 = %s%n", c3);

    // String
    System.out.println("#### STRING ####");
    final String s1 = "010203040506070809\n111213141516171819\n\t212223242526272829\r313233343536373839";
    // TAB and CR are ignored in IJ Terminal
    // CR also changes line in Eclipse Terminal
    System.out.println(s1);

    // Arithmetic
    System.out.println("#### ARITHMETIC ####");
    final int i5 = 4;
    final int i6 = 0;
    final double d5 = 4.0;
    final double d6 = 0.0;
    try {
      @SuppressWarnings("NumericOverflow,divzero")
      final int r1 = i5 / i6; // java.lang.ArithmeticException: / by zero
      System.out.println(r1);
    } catch (final ArithmeticException e) {
      // noinspection ThrowablePrintedToSystemOut
      System.out.println(e);
    }
    try {
      @SuppressWarnings("NumericOverflow,divzero")
      final double r2 = d5 / d6; // Infinity
      System.out.println(r2);
    } catch (final ArithmeticException e) {
      // noinspection ThrowablePrintedToSystemOut
      System.out.println(e);
    }
  }
}
