package task.task02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PersonInfo {
  public static void main(String[] args) throws IOException {
    int weight;
    double height;

    final BufferedReader inWeight = new BufferedReader(new InputStreamReader(System.in));
    System.out.print("몸무게 입력: ");
    weight = Integer.parseInt(inWeight.readLine());
    final BufferedReader inHeight = new BufferedReader(new InputStreamReader(System.in));
    System.out.print("키 입력: ");
    height = Double.parseDouble(inHeight.readLine());

    System.out.println("몸무게: " + weight + " | 키: " + height);
  }
}
