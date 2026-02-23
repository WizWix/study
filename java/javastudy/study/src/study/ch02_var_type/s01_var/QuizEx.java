package study.ch02_var_type.s01_var;

import helper.util.Color;

public class QuizEx {
  @SuppressWarnings({ "UnusedAssignment", "ConstantValue" })
  public static void main(String[] args) {
    // #### Q2 ####
    System.out.println(Color.cyan + "#### Q2 ####" + Color.reset);
    final var modelName = 10;
    //    var 6hour = 10; // invalid variable name (start with number)
    //    var class = 10; // invalid variable name (identifier)
    final var $value = 10;
    final var _age = 10;
    //    var int = 10; // invalid variable name (identifier)

    // #### Q3 ####
    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
    int sum;
    final int score1 = 0;
    final int score2 = 10; // added ' = 10' to make it compilable
    sum = score1 + score2;

    // #### Q4 ####
    System.out.println(Color.cyan + "#### Q4 ####" + Color.reset);
    int v1 = 0;
    // noinspection ConstantValue
    if (true) {
      int v2 = 0;
      int v3 = 0; // added line to make it compilable
      // noinspection ConstantValue
      if (true) {
        //        int v3 = 0; // removed line to make it compilable
        v1 = 2;
        v2 = 1;
        v3 = 1;
      }
      v1 = v2 + v3;
    }
    System.out.println(v1);
  }
}
