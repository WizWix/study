package study.ch13_collection.s02_lifofifo;

import lombok.AllArgsConstructor;

import java.util.LinkedList;
import java.util.Queue;

@AllArgsConstructor
class Message {
  String command;
  String to;
}

public class QueueEx {
  public static void main(String[] args) {
    Queue<Message> q = new LinkedList<>();
    q.offer(new Message("sendMail", "홍길동"));
    q.offer(new Message("sendSMS", "신용권"));
    q.offer(new Message("sendKTalk", "홍두께"));

    while (!q.isEmpty()) {
      Message m = q.poll();
      switch (m.command) {
      case "sendMail" -> System.out.println("Sending E-Mail to " + m.to);
      case "sendSMS" -> System.out.println("Sending SMS to " + m.to);
      case "sendKTalk" -> System.out.println("Sending KTalk to " + m.to);
      default -> throw new IllegalArgumentException();
      }
    }
  }
}
