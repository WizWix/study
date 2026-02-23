package helper.util;

public final class Sleep {
  @SuppressWarnings("ThrowablePrintedToSystemOut")
  public static void sleep(int millis) {
    try {
      Thread.sleep(millis);
    } catch (Exception e) {
      System.err.println(e);
    }
  }
}
