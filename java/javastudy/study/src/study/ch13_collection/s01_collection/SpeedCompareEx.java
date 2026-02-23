package study.ch13_collection.s01_collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class SpeedCompareEx {
  @SuppressWarnings({ "ForLoopReplaceableByForEach", "StatementWithEmptyBody" })
  public static void main(String[] args) {
    List<String> l1 = new ArrayList<>();
    List<String> l2 = new LinkedList<>();

    // Fill the lists
    for (int i = 0 ; i < 10000 ; i++) {
      l1.add(String.valueOf(i));
      l2.add(String.valueOf(i));
    }

    calculateTime("ArrayList (index for)",
                  () -> { for (int i = 0 ; i < l1.size() ; i++) { String ignored = l1.get(i); } });

    calculateTime("ArrayList (enhanced for)", () -> { for (String ignored : l1) {} });

    calculateTime("ArrayList (iterator)", () -> { l1.iterator().forEachRemaining(SpeedCompareEx::nullAction); });

    calculateTime("LinkedList (index for)",
                  () -> { for (int i = 0 ; i < l2.size() ; i++) { String ignored = l2.get(i); } });

    calculateTime("LinkedList (enhanced for)", () -> { for (String ignored : l2) {} });

    calculateTime("LinkedList (iterator)", () -> { l2.iterator().forEachRemaining(SpeedCompareEx::nullAction); });
  }

  private static void calculateTime(String title, Runnable operation) {
    long startTime = System.nanoTime();
    operation.run();
    long endTime = System.nanoTime();
    System.out.printf("%s: %.9f seconds%n", title, (double) (endTime - startTime) / 1_000_000_000.0);
  }

  private static void nullAction(Object o) {}
}
