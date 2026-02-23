package task.task07.e2;

import org.jetbrains.annotations.NotNull;

class Account {
  final String accountNo;
  final String ownerName;
  public int balance;

  public Account(final String accountNo, final String ownerName, final int balance) {
    this.accountNo = accountNo;
    this.ownerName = ownerName;
    this.balance = balance;
  }

  public void deposit(int amount) {
    if (amount <= 0) throw new IllegalArgumentException("deposit amount must be higher than 0");
    else balance += amount;
  }

  public int withdraw(int amount) {
    if (amount > balance) throw new IllegalArgumentException("withdraw amount is higher than balance");
    else {
      balance -= amount;
      return amount;
    }
  }

  @Override
  public String toString() {
    return String.format("Account[accountNo=%s][ownerName=%s][balance=%s]", accountNo, ownerName, balance);
  }
}

class CheckingAccount extends Account {
  final String cardNo;

  public CheckingAccount(final String accountNo, final String ownerName, final int balance, final String cardNo) {
    super(accountNo, ownerName, balance);
    this.cardNo = cardNo;
  }

  @SuppressWarnings("UnusedReturnValue")
  public int pay(String cardNo, int amount) {
    if (!this.cardNo.equals(cardNo)) throw new IllegalArgumentException("cardNo does not match");
    if (amount > balance) throw new IllegalArgumentException("pay amount is higher than balance");
    balance -= amount;
    return amount;
  }

  @Override
  public String toString() {
    return String.format("CheckingAccount[accountNo=%s][ownerName=%s][balance=%s][cardNo=%s]", accountNo, ownerName, balance, cardNo);
  }
}

class CreditLineAccount extends Account {
  public final int creditLine;

  public CreditLineAccount(final String accountNo, final String ownerName, final int balance, final int creditLine) {
    super(accountNo, ownerName, balance);
    this.creditLine = creditLine;
  }

  @Override
  public int withdraw(int amount) {
    return super.withdraw(amount);
  }

  @Override
  public String toString() {
    return String.format("CreditLineAccount[accountNo=%s][ownerName=%s][balance=%s][creditLine=%s]", accountNo, ownerName, balance, creditLine);
  }
}

class BonusPointAccount extends Account {
  final int bonusPoint;

  public BonusPointAccount(final String accountNo, final String ownerName, final int balance, final int bonusPoint) {
    super(accountNo, ownerName, balance);
    this.bonusPoint = bonusPoint;
  }

  @Override
  public void deposit(int amount) {
    super.deposit(amount);
  }

  @Override
  public String toString() {
    return String.format("BonusPointAccount[accountNo=%s][ownerName=%s][balance=%s][bonusPoint=%s]", accountNo, ownerName, balance, bonusPoint);
  }
}

public class PolyMain {
  public static void main(String[] args) {
    Account a1 = new Account("111-222-333", "임꺽정", 10000);
    CheckingAccount a2 = new CheckingAccount("444-555-666", "홍길동", 20000, "1111-2222-3333-4444");
    CreditLineAccount a3 = new CreditLineAccount("777-888-999", "김선달", 3000, 200000);
    BonusPointAccount a4 = new BonusPointAccount("000-000-000", "김미영", 0, 0);

    a1.deposit(1234);
    a2.deposit(5678);
    a3.deposit(9012);
    a4.deposit(3456);
    a1.withdraw(1234);
    a2.withdraw(5678);
    a3.withdraw(9012);
    a4.withdraw(3456);

    a2.deposit(100);
    a2.pay("1111-2222-3333-4444", 100);

    System.out.println(a1);
    System.out.println(a2);
    System.out.println(a3);
    System.out.println(a4);
    System.out.println();

    printAccInfo(a1);
    printAccInfo(a2);
    printAccInfo(a3);
    printAccInfo(a4);
  }

  private static void printAccInfo(@NotNull Account a) {
    System.out.printf("계좌번호: %s%n예금주 이름: %s%n잔액: %s%n%n", a.accountNo, a.ownerName, a.balance);
  }
}
