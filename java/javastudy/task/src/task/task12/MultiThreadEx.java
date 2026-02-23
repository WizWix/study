package task.task12;

import lombok.AllArgsConstructor;

@AllArgsConstructor
class Account {
  String accountNo;
  String ownerName;
  int balance;

  public void deposit(int amount) {
    if (amount >= 0) this.balance += amount;
    else throw new IllegalArgumentException("Deposit amount must be same or higher than 0");
  }

  public int withdraw(int amount) {
    if (amount >= 0) {
      if (this.balance >= amount) {
        this.balance -= amount;
        return amount;
      } else throw new RuntimeException("Balance is lower than withdraw");
    } else throw new IllegalArgumentException("Withdraw amount must be same or higher than 0");
  }
}

class SharedArea {
  Account acc1;
  Account acc2;

  public int getTotal() { return acc1.balance + acc2.balance; }
}

class TransferThread extends Thread {
  final SharedArea sa;

  public TransferThread(final SharedArea sa) { this.sa = sa; }

  public synchronized void run() {
    for (int cnt = 0 ; cnt < 12 ; cnt++) {
      // this code cause thread to mess up print thing
      // So I need to use 'join' to force PrintThread to work after TransferThread complete
      int amount = sa.acc1.withdraw(1000000);
      System.out.printf("%s 계좌: %,d 인출", sa.acc1.ownerName, amount);
      System.out.print(" | ");
      sa.acc2.deposit(amount);
      System.out.printf("%s 계좌: %,d 입금%n", sa.acc2.ownerName, amount);
      // sa.acc1.withdraw(1000000);
      // System.out.print("withdraw");
      // sa.acc2.deposit(1000000);
      // System.out.println("deposit");
      try { Thread.sleep(50); } catch (InterruptedException e) { System.out.println(e.getMessage()); }
    }
  }
}

class PrintThread extends Thread {
  final SharedArea sa;

  public PrintThread(final SharedArea sa) { this.sa = sa; }

  public void run() {
    for (int cnt = 0 ; cnt < 3 ; cnt++) {
      System.out.printf("계좌 잔액 합계: %,d%n", sa.getTotal());
      try { Thread.sleep(50); } catch (InterruptedException e) { System.out.println(e.getMessage()); }
    }
  }
}

public class MultiThreadEx {
  public static void main(String[] args) {
    SharedArea sa = new SharedArea();
    sa.acc1 = new Account("1111", "이수일", 20000000);
    sa.acc2 = new Account("2222", "심순애", 10000000);

    TransferThread tt = new TransferThread(sa);
    PrintThread pt = new PrintThread(sa);

    try {
      tt.start();
      tt.join();
      pt.start();
    } catch (InterruptedException ignored) {}
  }
}
