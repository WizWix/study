package task.task04;

import org.jetbrains.annotations.NotNull;

public class Book implements Comparable<Book> {
  public int id;
  public String title;
  public String publisher;
  public int price;

  public Book(int id, String title, String publisher, int price) {
    this.id = id;
    this.title = title;
    this.publisher = publisher;
    this.price = price;
  }

  @Override
  public int compareTo(@NotNull Book o) { return Integer.compare(this.id, o.id); }
}
