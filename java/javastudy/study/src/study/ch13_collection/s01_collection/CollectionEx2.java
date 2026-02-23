package study.ch13_collection.s01_collection;

import helper.ext.PrintStreamExtension;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.ExtensionMethod;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

@SuppressWarnings({ "WhileLoopReplaceableByForEach", "ForLoopReplaceableByForEach" })
@ExtensionMethod(PrintStreamExtension.class)
public class CollectionEx2 {
  public static void main(String[] args) {
    System.out.printSep('=');

    String[] l2 = { "0001", "100", "20", "30" };
    Arrays.sort(l2);
    System.out.println((Object[]) l2);
    //
    l2 = (String[]) Arrays.stream(l2).sorted().toArray();
    System.out.println((Object[]) l2);

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    ArrayList<Object> l3 = new ArrayList<>();
    l3.add("3");
    l3.add(4444);
    l3.add(123.456);

    System.out.println(l3);
    for (int i = 0 ; i < l3.size() ; i++) System.out.print(l3.get(i));
    System.out.println();
    for (Object o : l3) System.out.print(o);
    System.out.println();
    Iterator<Object> l3i = l3.iterator();
    while (l3i.hasNext()) System.out.print(l3i.next());
    System.out.println();
    for (Iterator<Object> l3i2 = l3.iterator() ; l3i2.hasNext() ; ) { System.out.print(l3i2.next()); }
    System.out.println();

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    ArrayList<Phone> l4 = new ArrayList<>();
    l4.add(new Phone("4"));
    l4.add(new Phone("2"));
    l4.add(new Phone("1"));
    l4.add(new Phone("3"));
    l4.add(new Phone("5"));
    System.out.println(l4);
    l4.sort(null);
    System.out.println(l4);

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    ArrayList<String> l5 = new ArrayList<>();
    l5.add("h1");
    l5.add("h2");
    l5.add("b3");
    l5.add("b65");
    //
    for (String str : l5) System.out.print(str);
    System.out.println();
    //
    System.out.println(l5);
    //
    l5.sort(null);
    System.out.println(l5);

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    HashMap<String, String> h1 = new HashMap<>();
    h1.put("a", "aaa");
    h1.put("b", "bbb");
    h1.put("c", "ccc");
    h1.put("d", "ddd");
    h1.put("e", "eee");

    System.out.println(h1);

    System.out.print("Keys:");
    for (var s : h1.keySet()) System.out.print(s);
    System.out.println();
    System.out.print("KV:");
    for (var e : h1.entrySet()) System.out.printf("[%s, %s], ", e.getKey(), e.getValue());
    System.out.println();
    System.out.print("KV (Iterator):");
    h1.entrySet().iterator().forEachRemaining((e) -> System.out.printf("[%s, %s], ", e.getKey(), e.getValue()));
    System.out.println();

    /// ----------------------------------------------------------------------------------------
    System.out.printSep();

    HashMap<Name, Integer> h2 = new HashMap<>();
    h2.put(new Name("fn1", "ln1"), 10);
    h2.put(new Name("fn2", "ln2"), 20);
    h2.put(new Name("fn3", "ln3"), 30);
    h2.put(new Name("fn4", "ln4"), 40);

    System.out.println(h2);

    System.out.println(h2.get(new Name("fn1", "ln1")));
  }
}

@ToString
@NoArgsConstructor
@AllArgsConstructor
class Phone implements Comparable<Phone> {
  String app;

  @Override
  public int compareTo(@NotNull final Phone o) { return this.app.compareTo(o.app); }
}

class Name {
  String firstName;
  String lastName;

  public Name(String firstName, String lastName) {
    this.firstName = firstName;
    this.lastName = lastName;
  }

  protected boolean canEqual(final Object other) { return other instanceof Name; }

  @Override
  public int hashCode() { return Objects.hash(firstName, lastName); }

  @Override
  public boolean equals(final Object o) {
    if (!(o instanceof final Name name)) return false;
    return Objects.equals(firstName, name.firstName) && Objects.equals(lastName, name.lastName);
  }

  public String toString() { return "Name(firstName=" + this.firstName + ", lastName=" + this.lastName + ")"; }
}
