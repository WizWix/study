package task.task05;

import java.util.Scanner;

public class ArrayTest4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String[] names = { "홍길동", "전우치", "이도", "세종대왕", "이민지", "이나라", "이민수" };
    int index = -1;
    do {
      System.out.print("검색할 이름: ");
      String src = sc.nextLine().strip();

      for (int i = 0 ; i < names.length ; i++) if (src.equals(names[i])) index = i;
      if (index != -1) {
        System.out.printf("%s은(는) 배열의 %d 인덱스에서 찾았습니다.", src, index);
        break;
      } else {
        System.out.println("해당 이름이 존재하지 않습니다.");
      }
    } while (true);
  }
}
