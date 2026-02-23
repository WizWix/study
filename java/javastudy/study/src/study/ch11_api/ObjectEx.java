package study.ch11_api;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;

class Member {
  private final String id;

  public Member(final String id) { this.id = id; }

  @Override
  public boolean equals(Object o) {
    if (o instanceof Member m) return id.equals(m.id);
    return false;
  }
}

/** Key with overriding <code>equals()</code> only (not <code>hashCode()</code>) */
class Key1 {
  final int num;

  Key1(final int num) { this.num = num; }

  // This will make `==` and `.equals()` method works
  @Override
  public boolean equals(Object o) {
    if (o instanceof Key1 k) return num == k.num;
    return false;
  }
}

/** Key with overriding both <code>equals()</code> and <code>hashCode()</code> */
class Key2 extends Key1 {
  Key2(final int num) { super(num); }

  // 'equals()' is inherited from 'Key1'

  @Override
  public int hashCode() { return this.num; }
}

class SmartPhone {
  private final String company;
  private final String os;

  public SmartPhone(final String company, final String os) {
    this.company = company;
    this.os = os;
  }

  @Override
  public String toString() { return "SmartPhone[company=%s][os=%s]".formatted(company, os); }
}

class Rect implements Cloneable {
  private final double width;
  private final double height;

  public Rect(final double width, final double height) {
    this.width = width;
    this.height = height;
  }

  @Override
  public Rect clone() {
    try { return (Rect) super.clone(); } catch (CloneNotSupportedException e) { throw new AssertionError(); }
  }

  @Override
  public String toString() { return "Rect[%s x %s]".formatted(width, height); }
}

// =====================================================================================================================

public class ObjectEx {
  public static void main(String[] args) {
    Member m1 = new Member("Blue");
    Member m2 = new Member("Blue");
    Member m3 = new Member("Red");
    if (m1.equals(m2)) System.out.println("m1 == m2");
    else System.out.println("m1 != m2");
    if (m1.equals(m3)) System.out.println("m1 == m3");
    else System.out.println("m1 != m3");

    System.out.println("----------------");

    System.out.println("Checking Key1 hashCode()");

    Key1 k1a = new Key1(100);
    Key1 k1b = new Key1(100);
    // 'k1a.equals(k1b)' and 'k1a == k1b' will return 'true' because of 'equals()' override
    HashMap<Key1, String> hm1 = new HashMap<>();
    hm1.put(new Key1(100), "TEST");
    boolean kr1 = false;
    try { kr1 = hm1.get(new Key1(100)).equals("TEST"); } catch (NullPointerException ignored) {}
    System.out.println("k1a =hashCode()= k1b : " + kr1);

    System.out.println("----------------");

    System.out.println("Checking Key2 hashCode()");

    HashMap<Key2, String> hm2 = new HashMap<>();
    hm2.put(new Key2(100), "TEST");
    boolean kr2 = false;
    try { kr2 = hm2.get(new Key2(100)).equals("TEST"); } catch (NullPointerException ignored) {}
    System.out.println("k2a =hashCode()= k2b : " + kr2);

    System.out.println("----------------");

    SmartPhone smp = new SmartPhone("Samsung", "Android");
    System.out.println(smp);

    System.out.println("----------------");

    GregorianCalendar g1 = new GregorianCalendar(2025, Calendar.JANUARY, 1, 12, 15, 11);
    System.out.printf("%tF%n", g1);
    GregorianCalendar g2 = (GregorianCalendar) g1.clone();
    System.out.printf("%1$tF %1$tr%n", g2);
    System.out.println("g1 == g2 : " + (g1 == g2));
    System.out.println("g1 equals g2 : " + (g1.equals(g2)));

    System.out.println("----------------");

    Rect r1 = new Rect(10000.555, 200.888815);
    System.out.println(r1);
    Rect r2 = r1.clone();
    System.out.println(r2);

    System.out.println("----------------");
  }
}
