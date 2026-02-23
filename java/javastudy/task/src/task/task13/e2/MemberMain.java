package task.task13.e2;

import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
class MemberBean {
  String id;
  String pw;
  String name;

  @Override
  public String toString() { return "ID: %s%nPW: %s%nName: %s%n%s".formatted(id, pw, name, "---------"); }
}

class MemberSetData {
  private final List<MemberBean> list;

  public MemberSetData() {
    list = new ArrayList<>();
    list.add(new MemberBean("hong", "1234", "홍길동"));
    list.addAll(
        List.of(new MemberBean[] { new MemberBean("admin", "1111", "김창수"), new MemberBean("abcd", "3333", "이순신") }));
  }

  public List<MemberBean> getData() { return list; }
}

public class MemberMain {
  public static void main(String[] args) {
    List<MemberBean> l = new MemberSetData().getData();

    System.out.println("==== printData ====");
    for (MemberBean m : l) printData(m);
    System.out.println("==== printDatas ====");
    printDatas(l);
    System.out.println("==== printDatasGeneric ====");
    printDatasGeneric(l);
  }

  private static void printData(MemberBean m) { System.out.println(m); }

  private static void printDatas(List<MemberBean> ml) { for (MemberBean m : ml) printData(m); }

  private static void printDatasGeneric(List<?> l) { l.forEach(System.out::println); }
}
