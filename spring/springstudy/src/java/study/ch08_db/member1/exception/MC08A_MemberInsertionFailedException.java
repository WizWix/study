package study.ch08_db.member1.exception;

public class MC08A_MemberInsertionFailedException extends RuntimeException {
  public MC08A_MemberInsertionFailedException() {
    super();
  }

  public MC08A_MemberInsertionFailedException(String message) {
    super(message);
  }

  public MC08A_MemberInsertionFailedException(String message, Throwable cause) {
    super(message, cause);
  }
}
