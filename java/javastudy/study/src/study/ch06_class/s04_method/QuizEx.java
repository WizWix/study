package study.ch06_class.s04_method;

public class QuizEx {
  public static void main(String[] args) {
    MemberService ms = new MemberService();
    boolean result = ms.login("hong", "12345");
    if (result) {
      System.out.println("로그인");
      ms.logout("hong");
    } else {
      System.out.println("ID / PW 미일치");
    }

    System.out.println("----------------");

    Printer p = new Printer();
    p.println(10, 20, 30);
    p.println(true, false, true);
    p.println(5.7, 88.31F);
    p.println("홍길동", "ㅁㅁㅁ");
  }
}

class MemberService {
  final String id = "hong";
  final String pw = "12345";
  boolean isLoggedIn = false;

  public boolean login(String id, String pw) {
    if (this.id.equals(id) && this.pw.equals(pw)) {
      this.isLoggedIn = true;
      return true;
    }
    return false;
  }

  public void logout(String id) {
    if (this.id.equals(id)) {
      System.out.println("로그아웃 되었습니다.");
      this.isLoggedIn = false;
    }
  }
}

class Printer {
  public void println(int... a) {
    for (int i : a) System.out.print(i + " ");
    System.out.println();
  }

  public void println(boolean... a) {
    for (boolean i : a) System.out.print(i + " ");
    System.out.println();
  }

  public void println(double... a) {
    for (double i : a) System.out.print(i + " ");
    System.out.println();
  }

  public void println(String... a) {
    for (String i : a) System.out.print(i + " ");
    System.out.println();
  }
}