package study.ch06_class.s03_ctor;

import helper.util.Color;

public class QuizEx {
  public static void main(String[] args) {
    System.out.println(Color.cyan + "#### Q1 ####" + Color.reset);
    Member user1 = new Member("홍길동", "hong");
    System.out.println(user1);

    System.out.println(Color.cyan + "#### Q3 ####" + Color.reset);
  }
}

record Member(String name, String id) {

  @Override
  public String toString() { return String.format("Member[name=%s][id=%s]", this.name, this.id); }
}

record Board(String title, String content, String writer, String date, int hitCount) {
  public Board(final String title, final String content) { this(title, content, "로그인한 회원아이디", "현재 컴퓨터 날짜", 0); }

  public Board(final String title, final String content, final String writer) {
    this(title, content, writer, "현재 컴퓨터 날짜", 0);
  }

  public Board(final String title, final String content, final String writer, final String date) {
    this(title, content, writer, date, 0);
  }
}