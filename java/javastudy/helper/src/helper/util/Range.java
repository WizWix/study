package helper.util;

import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.NoSuchElementException;

// IDE is so dumb to suggest converting this class into record!
@SuppressWarnings("ClassCanBeRecord")
public final class Range implements Iterable<Integer> {
  private final int start;
  private final int limit;

  public Range(int limit) { this(0, limit); }

  public Range(int start, int limit) {
    if (start > limit) throw new IllegalArgumentException("Start value cannot be greater than the limit.");
    this.start = start;
    this.limit = limit;
  }

  @Override
  @NotNull
  public Iterator<Integer> iterator() {
    final int min = start;
    final int max = limit;
    return new Iterator<>() {
      private int current = min;

      @Override
      public boolean hasNext() { return current < max; }

      @Override
      public Integer next() {
        if (hasNext()) return current++;
        else throw new NoSuchElementException("Range reached the end");
      }

      @Override
      public void remove() { throw new UnsupportedOperationException("Can't remove values from a Range"); }
    };
  }
}
