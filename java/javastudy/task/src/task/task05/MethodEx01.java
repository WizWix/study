package task.task05;

public class MethodEx01 {
  public static void main(String[] args) {
    Account obj1 = new Account("111-222-33333", "김철수", 250000);
    Account obj2 = new Account("555-666-77777", "이창희", 380000);

    obj1.deposit(50000);
    obj2.withdraw(20000);

    printAccount(obj1);
    printAccount(obj2);
  }

  static void printAccount(Account obj) {
    System.out.printf("Balance of %s is %d%n", obj.ownerName, obj.balance);
  }
}
