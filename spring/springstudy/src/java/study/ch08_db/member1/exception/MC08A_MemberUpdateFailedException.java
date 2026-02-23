package study.ch08_db.member1.exception;

public class MC08A_MemberUpdateFailedException extends RuntimeException {
  public MC08A_MemberUpdateFailedException() {
    super();
  }

  public MC08A_MemberUpdateFailedException(String message) {
    super(message);
  }

  public MC08A_MemberUpdateFailedException(String message, Throwable cause) {
    super(message, cause);
  }
}
