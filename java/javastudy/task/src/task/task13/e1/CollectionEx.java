package task.task13.e1;

import helper.ext.PrintStreamExtension;
import lombok.experimental.ExtensionMethod;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@ExtensionMethod(PrintStreamExtension.class)
public class CollectionEx {
  public static void main(String[] args) {
    List<String> l1 = new ArrayList<>();
    l1.add("복숭아");
    l1.add("포도");
    l1.add("참외");
    l1.add("사과");
    l1.add("바나나");
    l1.add("키위");
    l1.add("포도");
    l1.add("포도");
    System.out.println("l1 Count: " + l1.size());
    Iterator<String> l1i = l1.iterator();
    // noinspection WhileLoopReplaceableByForEach
    while (l1i.hasNext()) System.out.print(l1i.next());
    System.out.println();
    // noinspection ForLoopReplaceableByForEach
    for (int i = 0 ; i < l1.size() ; i++) System.out.print(l1.get(i));
    System.out.println();

    System.out.printSep();

    LinkedList<Character> l2 = new LinkedList<>();
    l2.add('a');
    l2.add('b');
    l2.add('c');
    // noinspection ForLoopReplaceableByForEach
    for (int i = 0 ; i < l2.size() ; i++) System.out.print(l2.get(i));
    System.out.println();
    Iterator<Character> l2i = l2.iterator();
    // noinspection WhileLoopReplaceableByForEach
    while (l2i.hasNext()) System.out.print(l2i.next());
    System.out.println();

    System.out.printSep();

    Queue<String> q1 = new LinkedList<>();
    q1.add("JAVA");
    q1.add("SCRIPT");
    q1.add("JSP");
    while (!q1.isEmpty()) System.out.print(q1.remove());
    System.out.println();
  }
}
