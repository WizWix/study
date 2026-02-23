package study.ch02_var_type.s04_sysio;

import java.util.Scanner;

public class ArgsEx {
  public static void main(String[] args) {
    double kor, eng, math;
    Scanner sc = new Scanner(System.in);
    double[] scores = new double[3];

    for (int i = 0 ; i < 3 ; i++) {
      switch (args.length) {
      case 3, 2, 1:
        scores[i] = Double.parseDouble(args[i]);
        break;
      default:
        System.out.print("Enter score " + (i + 1) + ": ");
        scores[i] = sc.nextDouble();
        break;
      }
    }
    kor = scores[0];
    eng = scores[1];
    math = scores[2];

    double total = kor + eng + math;
    double avg = total / 3;

    System.out.printf("국어: %.2f점, 영어: %.2f점, 수학: %.2f점%n", kor, eng, math);
    System.out.printf("총점: %.2f점, 평균: %.2f점", total, avg);
  }
}
