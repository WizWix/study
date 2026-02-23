package study.ch06_class.s05_inst_stat;

import lombok.Getter;

import java.util.Calendar;

public class BankEx {

  public static void main(String[] args) {
    Bank b1 = Bank.getInstance();
    System.out.println(b1.name); // 신한
    Bank b2 = Bank.getInstance();
    b2.name = "국민";
    System.out.println(b1.name); // 국민

    Bank b3 = Bank.getInstance("우리");
    System.out.println(b1.name); // 우리

    // noinspection ConstantValue
    if (b1 == b2) System.out.println("b1 == b2");
    else System.out.println("b1 != b2");

    System.out.println("----------------");

    Calendar c = Calendar.getInstance();
    int year = c.get(Calendar.YEAR);
    int month = c.get(Calendar.MONTH) + 1;
    int date = c.get(Calendar.DATE);

    System.out.println(year + "년 " + month + "월 " + date + "일 ");
  }
}

// Singleton : (private static final) instance + (private) ctor + (public) getInstance()
class Bank {
  @Getter
  private static final Bank instance = new Bank("신한");
  String name;

  private Bank(final String name) {
    this.name = name;
  }

  public static Bank getInstance(String name) {
    instance.name = name;
    return instance;
  }
}
