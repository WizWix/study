package study.ch13_collection.s01_collection;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Vector;

@AllArgsConstructor
class BoardV {
  String subject;
  String content;
  String writer;
}

public class VectorEx {
  public static void main(String[] args) {
    List<BoardV> l = new Vector<BoardV>();
    l.add(new BoardV("제목1", "내용1", "글쓴이1"));
    l.add(new BoardV("제목2", "내용2", "글쓴이2"));
    l.add(new BoardV("제목3", "내용3", "글쓴이3"));
    l.add(new BoardV("제목4", "내용4", "글쓴이4"));
    l.add(new BoardV("제목5", "내용5", "글쓴이5"));
    l.remove(2);
    l.remove(3);
    for (BoardV b : l) System.out.println(b.subject + " " + b.content + " " + b.writer);
  }
}
