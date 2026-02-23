package task.task10;

import lombok.Getter;
import lombok.Setter;

class ArgsException extends Exception {
  @Getter
  @Setter
  private int argsNum;

  public ArgsException(String message) { super(message); }

  // Getter and Setter are automatically created by Lombok Annotation
}

public class ExceptionTest7 {
  @SuppressWarnings({ "ThrowablePrintedToSystemOut", "RedundantSuppression" })
  public static void main(String[] args) {
    // I am lazy, so I've decided to manually manipulate 'args'
    // noinspection ConstantValue
    if (true) args = new String[] { "3", "5" };

    try {
      // noinspection ConstantValue
      if (args.length != 2) {
        ArgsException a = new ArgsException("Need two arguments");
        a.setArgsNum(args.length);
        throw a;
      } else {
        int n1 = Integer.parseInt(args[0]);
        int n2 = Integer.parseInt(args[1]);
        System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
      }
    } catch (ArgsException e) {
      System.out.println(e);
      System.out.println("Number of arguments: " + e.getArgsNum());
    }
  }
}
