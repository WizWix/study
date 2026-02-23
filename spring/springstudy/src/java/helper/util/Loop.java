package helper.util;

public final class Loop {
  private Loop() {
  }

  public static void loop(int times, LoopAction action) {
    for (int i = 0; i < times; i++) action.execute(i);
  }
}
