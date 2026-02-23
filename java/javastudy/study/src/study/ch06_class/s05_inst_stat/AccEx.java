package study.ch06_class.s05_inst_stat;

import lombok.Getter;

public class AccEx {
  @SuppressWarnings("AccessStaticViaInstance")
  public static void main(String[] args) {
    Acc a1 = new Acc();
    Acc a2 = new Acc();

    System.out.println(a1);
    System.out.println(a2);

    a1.acc(10);
    a2.acc(20);

    System.out.println("a1.total: " + a1.total);
    System.out.println("a1.grandTotal: " + a1.grandTotal);
    System.out.println("a2.total: " + a2.total);
    System.out.println("a2.grandTotal: " + a2.grandTotal);
    System.out.println("Acc.grandTotal: " + Acc.getGrandTotal());
  }
}

class Acc {
  @Getter
  public static int grandTotal = 0; // 전체 합계 // static - 객체 생성과 관련 없이 항상 존재
  public int total = 0; // 부분 합계 // instance - 객체 생성 후 메모리에 존재

  public void acc(int amount) {
    total += amount;
    grandTotal += amount;
  }
}