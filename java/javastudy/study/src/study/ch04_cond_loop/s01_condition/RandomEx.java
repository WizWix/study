package study.ch04_cond_loop.s01_condition;

import java.util.Arrays;

public class RandomEx {
  public static void main(String[] args) {
    int dice = (int) (Math.random() * 6) + 1;
    System.out.println(dice + "이(가) 나옴");
    int[] lotto = new int[6];
    for (int i = 0 ; i < 6 ; i++) {
      lotto[i] = (int) (Math.random() * 45) + 1;
    }
    System.out.println(Arrays.toString(lotto));
  }
}
