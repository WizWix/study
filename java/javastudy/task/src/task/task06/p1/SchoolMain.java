package task.task06.p1;

import task.task06.Util;

public class SchoolMain {
  public static void main(String[] args) {
    Student std = null;

    loop:
    while (true) {
      System.out.println("----------------------------------------------------------------------");
      System.out.println("1. 학생 정보 입력 | 2. 학생 총점 출력 | 3. 학생 평균 출력 | 4. 프로그램 종료");
      System.out.println("----------------------------------------------------------------------");
      System.out.print("선택> ");
      int sel = Util.getInt();
      switch (sel) {
      case 1:
        std = Student.createNew();
        System.out.println("==== 입력 완료 ====");
        break;
      case 2:
        if (std != null) std.printSum();
        break;
      case 3:
        if (std != null) std.printAvg();
        break;
      case 4:
        System.out.println("프로그램 종료");
        break loop;
      }
    }
  }
}
