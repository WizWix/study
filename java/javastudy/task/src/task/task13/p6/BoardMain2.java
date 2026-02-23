package task.task13.p6;

import lombok.Getter;
import task.task13.Util;

import java.util.HashMap;
import java.util.Objects;

@SuppressWarnings("ClassCanBeRecord")
class BoardVO2 {
  @Getter
  private final String author; // 작성자
  private final String subject; // 제목
  private final String email; // 이메일
  private final String content; // 내용
  @Getter
  private final String password; // 비밀번호

  public BoardVO2(final String author, final String subject, final String email, final String content, final String password) {
    this.author = author;
    this.subject = subject;
    this.email = email;
    this.content = content;
    this.password = password;
  }

  @Override
  public int hashCode() { return Objects.hash(author, subject, email, content, password); }

  @Override
  public boolean equals(final Object o) {
    if (!(o instanceof final BoardVO2 b)) return false;
    return Objects.equals(author, b.author) && Objects.equals(subject, b.subject) &&
        Objects.equals(email, b.email) && Objects.equals(content, b.content) && Objects.equals(password, b.password);
  }

  @Override
  public String toString() {
    // noinspection StringBufferMayBeStringBuilder,StringBufferReplaceableByString
    final StringBuffer sb = new StringBuffer();
    sb.append("작성자: ").append(author).append(" | ");
    sb.append("이메일: ").append(email).append(" | ");
    sb.append("제목: ").append(subject).append(" | ");
    sb.append("내용: ").append(content);
    return sb.toString();
  }
}

class BoardSVC2 {
  private final HashMap<BoardVO2, Integer> list = new HashMap<>();

  public void addArticle() {
    System.out.println("[새로운 게시판 글 작성]");
    System.out.print("작성자: ");
    String author = Util.getStr();
    System.out.print("이메일: ");
    String email = Util.getStr();
    System.out.print("비밀번호: ");
    String password = Util.getStr();
    System.out.print("제목: ");
    String subject = Util.getStr();
    System.out.print("글 내용: ");
    String content = Util.getStr();
    BoardVO2 b = new BoardVO2(author, subject, email, content, password);
    list.put(b, b.hashCode());
    System.out.println("[글 작성 완료]");
  }

  public void listArticle() {
    if (list.isEmpty()) System.out.println("게시판에 글이 없습니다.");
    else for (final BoardVO2 b : list.keySet()) System.out.println(b);
  }

  public void removeArticle() {
    System.out.println("[삭제할 글의 작성자와 비밀번호 입력]");
    System.out.print("작성자: ");
    String author = Util.getStr();
    System.out.print("비밀번호: ");
    String password = Util.getStr();
    list.keySet().removeIf(b -> author.equals(b.getAuthor()) && password.equals(b.getPassword()));
  }
}

public class BoardMain2 {
  public static void main(String[] args) {
    BoardSVC2 svc = new BoardSVC2();
    boolean isLoop = true;
    while (isLoop) {
      System.out.println("=====================================================");
      System.out.println("1. 게시판 글쓰기 | 2. 글 목록 보기 | 3. 글 삭제 | 4. 종료");
      System.out.println("=====================================================");
      System.out.print("선택> ");
      int sel = Util.getInt();
      switch (sel) {
      case 1 -> svc.addArticle();
      case 2 -> svc.listArticle();
      case 3 -> svc.removeArticle();
      case 4 -> isLoop = false;
      }
    }
  }
}
