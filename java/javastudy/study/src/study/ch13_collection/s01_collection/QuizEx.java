package study.ch13_collection.s01_collection;

import helper.ext.PrintStreamExtension;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.ExtensionMethod;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@Getter
@AllArgsConstructor
class BoardQ {
  private String title;
  private String content;
}

class BoardQDao {
  private final List<BoardQ> l;

  public BoardQDao() {
    this.l = new ArrayList<>();
    l.add(new BoardQ("제목1", "내용1"));
    l.add(new BoardQ("제목2", "내용2"));
    l.add(new BoardQ("제목3", "내용3"));
  }

  public List<BoardQ> getBoardList() { return l; }
}

@ToString
@AllArgsConstructor
class StudentQ {
  public int studentNum;
  public String name;

  @Override
  public int hashCode() { return studentNum; }

  @Override
  public boolean equals(final Object o) {
    if (!(o instanceof final StudentQ s)) return false;
    return studentNum == s.studentNum;
  }
}

@ExtensionMethod(PrintStreamExtension.class)
public class QuizEx {
  public static void main(String[] args) {
    BoardQDao d = new BoardQDao();
    List<BoardQ> lst = d.getBoardList();
    for (BoardQ b : lst) System.out.println(b.getTitle() + " - " + b.getContent());

    System.out.printSep();

    Set<StudentQ> set = new HashSet<>();
    set.add(new StudentQ(1, "홍길동"));
    set.add(new StudentQ(2, "신용권"));
    set.add(new StudentQ(1, "조민우")); // won't be saved

    Iterator<StudentQ> iter = set.iterator();
    // noinspection WhileLoopReplaceableByForEach
    while (iter.hasNext()) {
      StudentQ s = iter.next();
      System.out.println(s.studentNum + ": " + s.name);
    }

    System.out.println(set);
  }
}
