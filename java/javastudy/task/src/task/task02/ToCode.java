package task.task02;

public class ToCode {
  public static void main(String[] args) {
    char c = '자';
    System.out.println(c);
    // noinspection UnnecessaryUnicodeEscape,DataFlowIssue
    c = '\uc790';
    System.out.printf("%c%n", c);
  }
}
