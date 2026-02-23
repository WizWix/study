package task.task11.p5;

import java.util.Scanner;

public class SearchMain {
  private static final Scanner sc = new Scanner(System.in);

  private static final Member[] ml = { new Member("홍길동", 167, 77, "대한민국"), new Member("James", 187, 67, "미국"),
                                       new Member("다나까", 166, 57, "일본"), new Member("알파고", 177, 80, "미국"), new Member("인도인", 199, 77, "인도")
  };

  public static void main(String[] args) {
    System.out.println("[검색할 회원 이름을 입력하세요]");
    System.out.print("이름> ");
    String input = sc.nextLine().strip();
    boolean found = false;
    for (Member m : ml) {
      if (m.searchName(input)) {
        found = true;
        System.out.println("'" + input + "'으로 찾은 결과");
        System.out.println(m);
        break;
      }
    }
    if (!found) System.out.println("'" + input + "'으로 찾은 결과가 없습니다.");
  }
}
