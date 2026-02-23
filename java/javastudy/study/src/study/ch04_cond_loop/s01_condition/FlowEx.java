package study.ch04_cond_loop.s01_condition;

import java.util.Scanner;

public class FlowEx {
  public static void main(String[] args) {
    int kor, eng, math;
    var sc = new Scanner(System.in);
    //    Scanner sc = new Scanner(System.in);

    String[] scoresType = new String[] { "(korean)", "(english)", "(math)" };
    int[] scores = new int[3];

    for (int i = 0 ; i < 3 ; i++) {
      if (i < args.length) scores[i] = Integer.parseInt(args[i]);
      else {
        System.out.print("Enter score " + scoresType[i] + ": ");
        scores[i] = sc.nextInt();
      }
    }
    kor = scores[0];
    eng = scores[1];
    math = scores[2];

    if (kor + eng + math < 180) System.out.println("불합격: 총점 부족");
    else if (kor <= 40 || eng <= 40 || math <= 40) System.out.println("불합격: 과락");
    else System.out.println("합격");

    sc.close();
  }
}
