package study;

import java.util.UUID;

public class MiscEx {
  public static void main(String[] args) {
    UUID uuid = UUID.randomUUID();
    System.out.println(uuid);
    System.out.println(uuid.getMostSignificantBits());
    System.out.println(uuid.getLeastSignificantBits());
    System.out.println(uuid.variant());
  }
}
