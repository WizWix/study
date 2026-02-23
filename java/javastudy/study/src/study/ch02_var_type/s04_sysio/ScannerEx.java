package study.ch02_var_type.s04_sysio;

import java.util.Scanner;

public class ScannerEx {
  public static void main(String[] args) {
    final Scanner sc = new Scanner(System.in);

    System.out.print("Enter a line: ");
    System.out.println("First Token + 1: " + sc.nextInt() + 1);
    System.out.println("Second Token + 홍길동:" + sc.next() + "홍길동");
    System.out.println("Third Token (whole line): " + sc.nextLine().strip());
    System.out.println("------------");

    System.out.print("Enter a line: ");
    System.out.println("Fourth Token: " + sc.next());
    System.out.println("------------");

    System.out.println("Scanner Delimiter: " + sc.delimiter().toString());

    // Close Scanner
    sc.close();
  }
}
