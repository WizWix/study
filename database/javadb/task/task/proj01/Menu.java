package task.proj01;

import task.proj01.util.Color;
import task.proj01.util.Database;
import task.proj01.util.Scanner;

public class Menu {
  private Menu() {}

  public static boolean showMenu() {
    try { Thread.sleep(100); } catch (Exception ignored) {}
    System.out.println("=".repeat(32) + " 회원 관리 프로그램 " + "=".repeat(32));
    System.out.println("1. 회원 등록 | 2. 회원 목록 보기 | 3. 회원 정보 수정 | 4. 회원 정보 삭제 | 5. 프로그램 종료");
    System.out.println("=".repeat(81));
    System.out.print("선택> ");
    int sel = Scanner.getInt();
    switch (sel) {
    case 1 -> registerMemberMenu();
    case 2 -> listMembersMenu();
    case 3 -> editMemberMenu();
    case 4 -> deleteMemberMenu();
    case 5 -> { return false; }
    }
    return true;
  }

  private static void registerMemberMenu() {
    System.out.println("[등록할 회원 정보를 입력하세요]");
    System.out.print("이름: ");
    String name = Scanner.getStr();
    System.out.print("주소: ");
    String addr = Scanner.getStr();
    System.out.print("국가: ");
    String nation = Scanner.getStr();
    System.out.print("이메일: ");
    String email = Scanner.getStr();
    System.out.print("나이: ");
    int age = Scanner.getInt();

    MMSMember m = new MMSMember(name, addr, nation, email, age);
    Database.getInstance().addMember(m);
  }

  private static void listMembersMenu() {
    var arr = Database.getInstance().getMemberList();
    if (arr.isEmpty()) System.out.println(Color.red + "[회원 목록이 비어있습니다]" + Color.reset);
    else arr.forEach(System.out::println);
  }

  private static void editMemberMenu() {
    System.out.print("수정할 회원 이름: ");
    String name = Scanner.getStr();
    MMSMember m1 = Database.getInstance().getMember(name);
    if (m1 == null) return;
    MMSMember m2 = m1.clone();
    System.out.println("[수정할 회원 정보를 입력하세요]");
    System.out.print("국가 [" + m2.nation + "]: ");
    String nNation = Scanner.getStr();
    if (!nNation.isEmpty()) m2.nation = nNation;
    System.out.print("주소 [" + m2.addr + "]: ");
    String nAddr = Scanner.getStr();
    if (!nAddr.isEmpty()) m2.addr = nAddr;
    System.out.print("이메일 [" + m2.email + "]: ");
    String nEmail = Scanner.getStr();
    if (!nEmail.isEmpty()) m2.email = nEmail;
    System.out.print("나이 [" + m2.age + "]: ");
    int nAge = Scanner.getInt();
    if (nAge > 0) m2.age = nAge;
    Database.getInstance().updateMember(m1, m2);
  }

  private static void deleteMemberMenu() {
    System.out.print("삭제할 회원 이름: ");
    String name = Scanner.getStr();
    Database.getInstance().deleteMember(name);
  }
}
