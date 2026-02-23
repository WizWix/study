package task.task06.e1;

public class ArgsTest {
  public static void main(String[] args) {
    Args arg = new Args();
    arg.x = 100;
    int[] arr = new int[1];

    arg.add(arg.x); // x = x + 50; // no change: no returned primitive
    System.out.println("arg.x = " + arg.x);
    arg.add(arg); // arg.x = arg.x + 40; // 'arg' is reference, so is changed
    System.out.println("arg.x = " + arg.x);
    arg.addNew(arg); // arg = new Args(); // no change: 'arg' targets different instance but discarded
    System.out.println("arg.x = " + arg.x);
    arg.add(arr); // arr[0]++; // 'arr' is reference, so is changed
    System.out.println("arr[0] = " + arr[0]);
  }
}

class Args {
  int x;

  void add(int x) {
    x = x + 50;
  }

  void add(Args arg) {
    arg.x = arg.x + 40;
  }

  void addNew(Args arg) {
    arg = new Args();
  }

  void add(int[] arr) {
    arr[0]++;
  }
}
