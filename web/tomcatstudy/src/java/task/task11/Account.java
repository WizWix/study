package task.task11;

import java.io.Serializable;

public class Account implements Serializable {
  public String id;
  public String pw;

  public Account(String id, String pw) {
    this.id = id;
    this.pw = pw;
  }

  public String getId() { return id; }

  public String getPw() { return pw; }

  @Override
  public String toString() { return "Account[ID=%s][PW=%s]".formatted(id, pw); }
}
