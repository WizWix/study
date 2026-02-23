package study.ch13_collection.s01_collection;

import helper.ext.PrintStreamExtension;
import lombok.AllArgsConstructor;
import lombok.experimental.ExtensionMethod;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.Set;

@SuppressWarnings("WhileLoopReplaceableByForEach")
@ExtensionMethod(PrintStreamExtension.class)
public class CollectionEx {
  public static void main(String[] args) {
    List<String> l = new ArrayList<>();
    l.add("Java");
    l.add("JDBC");
    l.add("Servlet/JSP");
    l.add(2, "Database");
    l.add("iBATIS");

    System.out.println("Total: " + l.size());
    System.out.println("[2]: " + l.get(2));

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    for (int i = 0 ; i < l.size() ; i++) System.out.println("l[" + i + "]: " + l.get(i));

    l.remove(2);
    l.remove(2);
    l.remove("iBATIS");

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    for (int i = 0 ; i < l.size() ; i++) System.out.println("l[" + i + "]: " + l.get(i));

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    l.addFirst("Test");
    l.addLast("Alpha");
    l.add("Streamline");

    l.sort(Comparator.naturalOrder());

    for (int i = 0 ; i < l.size() ; i++) System.out.println("l[" + i + "]: " + l.get(i));

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    l.sort((o1, o2) -> -o1.compareTo(o2));

    for (int i = 0 ; i < l.size() ; i++) System.out.println("l[" + i + "]: " + l.get(i));

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    Set<MemberS> s = new HashSet<>();
    s.add(new MemberS("홍길동", 30));
    s.add(new MemberS("홍길동", 30));
    System.out.println("Set size: " + s.size());

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    Map<String, Integer> m = new HashMap<>();
    m.put("신용권", 85);
    // noinspection OverwrittenKey
    m.put("홍길동", 90);
    m.put("동장군", 80);
    // noinspection OverwrittenKey
    m.put("홍길동", 95);

    System.out.println("Map size: " + m.size());
    System.out.println("'홍길동': " + m.get("홍길동"));

    System.out.printSep();

    Set<String> ks = m.keySet();
    Iterator<String> ksi = ks.iterator();
    // noinspection WhileLoopReplaceableByForEach
    while (ksi.hasNext()) {
      String k = ksi.next();
      Integer v = m.get(k);
      System.out.println(k + ": " + v);
    }

    System.out.printSep();

    m.remove("홍길동");
    System.out.println("Map size: " + m.size());

    Set<Map.Entry<String, Integer>> es = m.entrySet();
    Iterator<Map.Entry<String, Integer>> esi = es.iterator();
    while (esi.hasNext()) {
      Map.Entry<String, Integer> e = esi.next();
      String k = e.getKey();
      Integer v = e.getValue();
      System.out.println(k + ": " + v);
    }

    System.out.printSep();

    m.clear();
    // noinspection ConstantValue
    System.out.println("Map size: " + m.size());

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    Map<StudentS, Integer> m2 = new HashMap<>();
    m2.put(new StudentS(1, "홍길동"), 95);
    m2.put(new StudentS(1, "홍길동"), 95);

    System.out.println("Map size: " + m2.size());

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    Map<String, String> m3 = new Hashtable<>();
    m3.put("spring", "12");
    m3.put("summer", "123");
    m3.put("fall", "1234");
    m3.put("winter", "12345");

    Scanner sc = new Scanner(System.in);
    while (true) {
      System.out.println("ID/PW!");
      System.out.print("ID: ");
      String id = sc.nextLine().strip();
      if (id.equals("quit")) break;
      System.out.print("PW: ");
      String pw = sc.nextLine().strip();
      if (m3.containsKey(id)) {
        if (m3.get(id).equals(pw)) {
          System.out.println("Logged in");
          break;
        } else System.out.println("PW mismatch");
      } else System.out.println("ID mismatch");
    }
  }
}

@AllArgsConstructor
class MemberS {
  String name;
  int age;

  @Override
  public int hashCode() { return name.hashCode() + age; }

  @Override
  public boolean equals(final Object o) {
    if (!(o instanceof final MemberS memberS)) return false;
    return age == memberS.age && Objects.equals(name, memberS.name);
  }
}

@AllArgsConstructor
class StudentS {
  int studentNo;
  String name;

  @Override
  public int hashCode() { return studentNo + name.hashCode(); }

  @Override
  public boolean equals(final Object o) {
    if (!(o instanceof final StudentS studentS)) return false;
    return studentNo == studentS.studentNo && Objects.equals(name, studentS.name);
  }
}
