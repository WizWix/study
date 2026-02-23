package task.task07.e3;

abstract class MessageSender {
  final String title;
  final String senderName;

  public MessageSender(final String title, final String senderName) {
    this.title = title;
    this.senderName = senderName;
  }

  abstract void sendMessage(String recipient);
}

class EmailSender extends MessageSender {
  final String senderAddr;
  final String emailBody;

  public EmailSender(final String title, final String senderName, final String senderAddr, final String emailBody) {
    super(title, senderName);
    this.senderAddr = senderAddr;
    this.emailBody = emailBody;
  }

  @Override
  public void sendMessage(String recipient) {
    System.out.println("--------------------------------");
    System.out.println("제목: " + title);
    System.out.println("보내는 사람: " + senderName + " " + senderAddr);
    System.out.println("받는 사람: " + recipient);
    System.out.println("내용: " + emailBody);
  }
}

class SMSSender extends MessageSender {
  final String returnPhoneNo;
  final String message;

  public SMSSender(final String title, final String senderName, final String returnPhoneNo, final String message) {
    super(title, senderName);
    this.returnPhoneNo = returnPhoneNo;
    this.message = message;
  }

  @Override
  public void sendMessage(String recipient) {
    System.out.println("--------------------------------");
    System.out.println("제목: " + title);
    System.out.println("보내는 사람: " + senderName + " " + returnPhoneNo);
    System.out.println("받는 사람: " + recipient);
    System.out.println("내용: " + message);
  }
}

public class SenderMain {
  public static void main(String[] args) {
    EmailSender s1 = new EmailSender("생일을 축하합니다.", "고객센터", "admin@gmarket.co.kr", "10%할인쿠폰이 발행되었습니다.");
    SMSSender s2 = new SMSSender("생일을 축하 합니다.", "고객센터", "02-999-9999", "10%할인 쿠폰이 발행 되었습니다.");

    s1.sendMessage("hatman@daum.net");
    s1.sendMessage("stickman@naver.com");
    s2.sendMessage("010-4434-1111");
  }
}
