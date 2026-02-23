package study.ch02_var_type.s02_types;

import java.io.IOException;
import java.util.Arrays;

public class SysIOEx {

  public static void main(String[] args) throws IOException {
    System.out.println("a");
    final String input = Arrays.toString(System.in.readAllBytes());
  }
}
