package study.ch01_start.login;

import java.util.Scanner;

public class LoginEx {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String id, pw;

    System.out.print("ID: ");
    String input = sc.nextLine().strip();
    String[] parts = input.split("\\s+");
    id = parts[0];
    if (parts.length > 1) {
      pw = parts[1];
    } else {
      System.out.print("PW: ");
      pw = sc.nextLine().strip();
    }

    System.err.printf("ID: [%s], PW: [%s]%n", id, pw);

    Login l = new Login();
    if (l.login(id, pw)) {
      System.out.println("login " + id);
      l.logout(id);
    } else System.out.println("failed to login");

    sc.close();
  }
}

class Login {
  private boolean isLoggedIn = false;

  boolean login(String id, String pw) {
    isLoggedIn = id.equals("java") && pw.equals("12345");
    return isLoggedIn;
  }

  void logout(String id) { if (isLoggedIn) System.out.println("logout " + id); }
}
