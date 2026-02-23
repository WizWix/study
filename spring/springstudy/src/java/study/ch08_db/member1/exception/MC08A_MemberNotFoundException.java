package study.ch08_db.member1.exception;

public class MC08A_MemberNotFoundException extends RuntimeException {
  public MC08A_MemberNotFoundException() {
    super();
  }

  public MC08A_MemberNotFoundException(String message) {
    super(message);
  }

  public MC08A_MemberNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }
}
