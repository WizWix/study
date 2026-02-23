package task.task06.e2;

class Account {
  String accountNo;
  String ownerName;
  int balance;

  public Account(final String accountNo, final String ownerName, final int balance) throws IllegalArgumentException {
    if (balance < 0) throw new IllegalArgumentException("Failed to create an object");
    this.accountNo = accountNo;
    this.ownerName = ownerName;
    this.balance = balance;
  }

  void deposit(int amount) {
    if (amount >= 0) balance += amount;
  }

  int withdraw(int amount) throws IllegalArgumentException {
    if (balance < amount) throw new IllegalArgumentException("Not enough balance");
    balance -= amount;
    return amount;
  }
}

public class AnswerEx {
  public static void main(String[] args) {
    try {
      Account a1 = new Account("77777777", "A", 1000000);
      System.out.println(a1.balance);
      Account a2 = new Account("00000000", "B", -1000000);
      System.out.println(a2.balance);
    } catch (IllegalArgumentException e) {
      // noinspection CallToPrintStackTrace
      e.printStackTrace();
    }
  }
}
