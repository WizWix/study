package task.task09;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class StringSet {
  private StringSet() {}

  public static String setToString(Set<String> set) {
    if (set == null || set.isEmpty()) return "";
    return String.join("|", set);
  }

  public static Set<String> stringToSet(String str) {
    if (str == null || str.isEmpty()) return new HashSet<>();
    String[] elems = str.split("\\|");
    return Arrays.stream(elems).map(String::trim).collect(Collectors.toSet());
  }
}
