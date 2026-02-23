package task.task10;

public class ExceptionTest6 {
  public static void main(String[] args) {
    try { m1(); } catch (Exception e) {
      System.out.println("Caller handled the exception:");
      // noinspection ThrowablePrintedToSystemOut
      System.out.println(e);
      //
      System.out.println("--------");
      System.out.println(e.getClass().getCanonicalName());
      System.out.println(e.getMessage());
      for (StackTraceElement l : e.getStackTrace()) {
        System.out.println(l.toString());
      }
    }
  }

  private static void m1() throws Exception { throw new Exception("Forced thrown Exception"); }
}
