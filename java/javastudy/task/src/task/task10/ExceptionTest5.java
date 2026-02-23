package task.task10;

public class ExceptionTest5 {
  @SuppressWarnings("CallToPrintStackTrace")
  public static void main(String[] args) {
    try { m1(); } catch (Exception e) { e.printStackTrace(); }
    try { m2(); } catch (Exception e) { e.printStackTrace(); }
    System.out.println("Quit");
  }

  // Checked Exception
  private static void m2() throws ClassNotFoundException { throw new ClassNotFoundException("EEE"); }

  // Unchecked Exception
  private static void m1() { throw new NullPointerException("E"); }
}
