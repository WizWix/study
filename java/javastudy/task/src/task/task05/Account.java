package task.task05;

public class Account {
  final String accountNo;
  final String ownerName;
  int balance;

  public Account(String accNo, String ownName, int bal) {
    this.accountNo = accNo;
    this.ownerName = ownName;
    this.balance = bal;
  }

  public void deposit(int dps) {
    this.balance += dps;
  }

  public void withdraw(int wdr) {
    this.balance -= wdr;
  }
}
