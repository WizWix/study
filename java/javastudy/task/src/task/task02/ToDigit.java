package task.task02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ToDigit {
  public static void main(String[] args) throws IOException {
    int num;
    final BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    System.out.print("Integer: ");
    num = Integer.parseInt(in.readLine());

    System.out.format("8진수: %1$o, 10진수: %1$d, 16진수: %1$x %n", num);
  }
}
