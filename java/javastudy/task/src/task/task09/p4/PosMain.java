package task.task09.p4;

import helper.ext.PrintStreamExtension;
import lombok.experimental.ExtensionMethod;
import task.task09.Util;

import java.util.ArrayList;
import java.util.Scanner;

class Login {
  final String userId = "admin";
  final String userPw = "1111";

  public boolean checkLogin() {
    System.out.print("ID: ");
    String inputId = Util.getStr();
    System.out.print("PW: ");
    String inputPw = Util.getStr();

    if (userId.equals(inputId) && userPw.equals(inputPw)) {
      System.out.println("Logged in!");
      return true;
    }
    System.out.println("Failed to login.");
    return false;
  }
}

@ExtensionMethod(PrintStreamExtension.class)
class Sales {
  final ArrayList<Product> ps = new ArrayList<>();

  public void addProduct(Product p) { ps.add(p); }

  public void orderGoods() {
    while (true) {
      System.out.println("====================");
      System.out.println("0. 관리자모드");
      listProduct();
      System.out.println("====================");
      System.out.print("선택> ");
      int sel = Util.getInt();
      if (sel == 0) return;
      if (sel <= ps.size()) {
        Product p = ps.get(sel - 1);
        System.out.printf("%s: 주문 수량> ", p.name);
        long c = Util.getLong();
        if (c <= 0) System.out.println("잘못된 수량.");
        else {
          long tp = p.price * c;
          System.out.printfn("%s %s개 = %,d", p.name, c, tp);
          System.out.print("받은 금액> ");
          long money = Util.getLong();
          if (money >= tp) {
            System.out.printfn("거스름돈: %s", money - tp);
            p.count += c;
          } else System.out.println("받은 금액 부족.");
        }
      } else System.out.println("잘못된 항목 선택.");
    }
  }

  public void listProduct() {
    for (int i = 0 ; i < ps.size() ; i++) {
      Product p = ps.get(i);
      System.out.printfn("%s. %s [%,d]", i + 1, p.name, p.price);
    }
  }

  public void calculateTotal() {
    long total = 0;
    for (int i = 0 ; i < ps.size() ; i++) {
      Product p = ps.get(i);
      long productTotal = p.count * p.price;
      System.out.printfn("%s. %s: 판매수량[%,d개] 판매금액[%,d원]", i + 1, p.name, p.count, productTotal);
      total += productTotal;
    }
    System.out.printfn("총 판매금액: %,d원", total);
  }
}

class Product {
  final String name;
  final int price;
  long count;

  public Product(final String name, final int price) {
    this.name = name;
    this.price = price;
    this.count = 0;
  }
}

public class PosMain {
  public static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    Login l = new Login();
    Sales s = new Sales();

    s.addProduct(new Product("우동", 4000));
    s.addProduct(new Product("라면", 3000));
    s.addProduct(new Product("돈가스", 5000));
    s.addProduct(new Product("김밥", 2500));
    s.addProduct(new Product("통감자", 2000));

    boolean loop = true;
    boolean isLoggedIn = false;

    while (loop) {
      if (!isLoggedIn) {
        isLoggedIn = l.checkLogin();
        continue;
      }
      System.out.println("==========================================");
      System.out.println("1. 상품정보 | 2. 판매개시 | 3. 정산 | 4. 종료");
      System.out.println("==========================================");
      System.out.print("선택> ");
      int sel = Util.getInt();
      switch (sel) {
      case 1 -> s.listProduct();
      case 2 -> s.orderGoods();
      case 3 -> s.calculateTotal();
      case 4 -> {
        System.out.println("프로그램 종료");
        loop = false;
      }
      }
    }
  }
}
