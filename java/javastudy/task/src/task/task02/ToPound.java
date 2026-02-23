package task.task02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ToPound {
  public static void main(String[] args) throws IOException {
    double weight;
    final BufferedReader inWeight = new BufferedReader(new InputStreamReader(System.in));
    System.out.print("KG: ");
    weight = Double.parseDouble(inWeight.readLine());
    System.out.println(weight + " kg = " + weight * 2.2 + " lb");
  }
}
