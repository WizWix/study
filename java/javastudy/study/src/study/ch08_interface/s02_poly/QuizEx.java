package study.ch08_interface.s02_poly;

import org.jetbrains.annotations.NotNull;

interface DataAccessObject {
  void select();

  void insert();

  void update();

  void delete();
}

class OracleDao implements DataAccessObject {
  private final String name = "Oracle DB";

  @Override
  public void select() { System.out.println(name + "에서 검색"); }

  @Override
  public void insert() { System.out.println(name + "에 삽입"); }

  @Override
  public void update() { System.out.println(name + "를 수정"); }

  @Override
  public void delete() { System.out.println(name + "에서 삭제"); }
}

class MySqlDao implements DataAccessObject {
  private final String name = "MySQL DB";

  @Override
  public void select() { System.out.println(name + "에서 검색"); }

  @Override
  public void insert() { System.out.println(name + "에 삽입"); }

  @Override
  public void update() { System.out.println(name + "를 수정"); }

  @Override
  public void delete() { System.out.println(name + "에서 삭제"); }
}

public class QuizEx {
  public static void main(String[] args) {
    dbWork(new OracleDao());
    dbWork(new MySqlDao());
  }

  private static void dbWork(@NotNull DataAccessObject o) {
    o.select();
    o.insert();
    o.update();
    o.delete();
  }
}
