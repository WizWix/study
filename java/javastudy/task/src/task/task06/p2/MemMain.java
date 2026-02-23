package task.task06.p2;

import task.task06.Util;

import java.util.Scanner;

public class MemMain {
  private static final Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    Member[] members;

    System.out.print("회원 수: ");
    int cnt = Util.getInt();
    members = new Member[cnt];

    boolean run = true;

    while (run) {
      System.out.println("--------------------------------------------------");
      System.out.println("1. 정보 입력 | 2. 정보 출력 | 3. 비만도 출력 | 4. 종료");
      System.out.println("--------------------------------------------------");
      System.out.print("선택> ");
      int sel = Util.getInt();
      switch (sel) {
      case 1:
        if (cnt < 1) continue;
        System.out.println("[회원 정보 입력]");
        for (int i = 0 ; i < cnt ; i++) {
          members[i] = Member.createNew();
          System.out.println("==============================");
        }
        break;
      case 2:
        if (members[0] == null) continue;
        System.out.println("[회원 정보 출력]");
        for (Member m : members) {
          System.out.println(m);
          System.out.println("==============================");
        }
        break;
      case 3:
        if (members[0] == null) continue;
        System.out.println("[회원 비만도 출력]");
        for (Member m : members) {
          System.out.println(m.getObesity());
          System.out.println("==============================");
        }
        break;
      case 4:
        System.out.println("프로그램 종료");
        run = false;
        break;
      }
    }
  }
}
