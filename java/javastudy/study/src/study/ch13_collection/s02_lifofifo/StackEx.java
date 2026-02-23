package study.ch13_collection.s02_lifofifo;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Stack;

@AllArgsConstructor
class Coin {
  @Getter
  private int value;
}

public class StackEx {
  public static void main(String[] args) {
    Stack<Coin> box = new Stack<>();
    box.push(new Coin(100));
    box.push(new Coin(50));
    box.push(new Coin(500));
    box.push(new Coin(10));

    while (!box.isEmpty()) {
      Coin c = box.pop();
      System.out.printf("Coin: %d%n", c.getValue());
    }
  }
}
