package helper.util;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

/**
 * Kind of implementing 'typeof' operator in Java, in a compact form.
 */

public final class Typeof {
  private Typeof() {
  }

  /* ---------- Class-based API (single source of truth) ---------- */
  public static @NotNull String of(final Class<?> clazz) {
    return of(clazz, true);
  }

  public static @NotNull String of(final Class<?> clazz, final boolean withColor) {
    final String name = (clazz == null) ? "null" : nameForClass(clazz);
    return withColor ? Color.green + name + Color.reset : name;
  }

  /* ---------- Core: get name for Class (handles primitives & arrays) ---------- */
  @SuppressWarnings("ConstantValue")
  @NotNull
  private static String nameForClass(final Class<?> c) {
    Class<?> t = c;
    int dims = 0;
    while (t.isArray()) {
      dims++;
      t = t.getComponentType();
    }
    String base = (t == null) ? "null" : t.getSimpleName();
    return base + "[]".repeat(Math.max(0, dims));
  }

  /* ---------- Primitive overloads delegate to Class-based API ---------- */
  public static @NotNull String of(final boolean ignored) {
    return of(boolean.class, true);
  }

  public static @NotNull String of(final boolean ignored, final boolean withColor) {
    return of(boolean.class, withColor);
  }

  public static @NotNull String of(final byte ignored) {
    return of(byte.class, true);
  }

  public static @NotNull String of(final byte ignored, final boolean withColor) {
    return of(byte.class, withColor);
  }

  public static @NotNull String of(final char ignored) {
    return of(char.class, true);
  }

  public static @NotNull String of(final char ignored, final boolean withColor) {
    return of(char.class, withColor);
  }

  public static @NotNull String of(final double ignored) {
    return of(double.class, true);
  }

  public static @NotNull String of(final double ignored, final boolean withColor) {
    return of(double.class, withColor);
  }

  public static @NotNull String of(final float ignored) {
    return of(float.class, true);
  }

  public static @NotNull String of(final float ignored, final boolean withColor) {
    return of(float.class, withColor);
  }

  public static @NotNull String of(final int ignored) {
    return of(int.class, true);
  }

  public static @NotNull String of(final int ignored, final boolean withColor) {
    return of(int.class, withColor);
  }

  public static @NotNull String of(final long ignored) {
    return of(long.class, true);
  }

  public static @NotNull String of(final long ignored, final boolean withColor) {
    return of(long.class, withColor);
  }

  public static @NotNull String of(final short ignored) {
    return of(short.class, true);
  }

  public static @NotNull String of(final short ignored, final boolean withColor) {
    return of(short.class, withColor);
  }

  /* ---------- Object-based API (handles wrappers, arrays, null) ---------- */
  public static @NotNull String of(final Object o) {
    return of(o, true);
  }

  public static @NotNull String of(final Object o, final boolean withColor) {
    if (o == null) return withColor ? Color.green + "null" + Color.reset : "null";
    return of(o.getClass(), withColor);
  }

  /* primitives: ensure the primitive overloads are chosen when primitives are passed */
  public static @NotNull String withType(final boolean i) {
    return formatWithType(String.valueOf(i), of(boolean.class, false));
  }

  /* ---------- withType: value displayed followed by colored type in parentheses ---------- */
  @NotNull
  @Contract(pure = true)
  private static String formatWithType(final String valueStr, final String typeName) {
    return String.format("%s%s(%s)%s", valueStr, Color.green, typeName, Color.reset);
  }

  public static @NotNull String withType(final byte i) {
    return formatWithType(String.valueOf(i), of(byte.class, false));
  }

  public static @NotNull String withType(final char i) {
    return formatWithType(String.valueOf(i), of(char.class, false));
  }

  public static @NotNull String withType(final double i) {
    return formatWithType(String.valueOf(i), of(double.class, false));
  }

  public static @NotNull String withType(final float i) {
    return formatWithType(String.valueOf(i), of(float.class, false));
  }

  public static @NotNull String withType(final int i) {
    return formatWithType(String.valueOf(i), of(int.class, false));
  }

  public static @NotNull String withType(final long i) {
    return formatWithType(String.valueOf(i), of(long.class, false));
  }

  public static @NotNull String withType(final short i) {
    return formatWithType(String.valueOf(i), of(short.class, false));
  }

  /* object/wrapper/array/null */
  public static @NotNull String withType(final Object o) {
    final String value = String.valueOf(o);
    final String typeName = of(o, false);
    return formatWithType(value, typeName);
  }
}
