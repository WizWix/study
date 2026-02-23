package study.ch11_api;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.Duration;

public class SystemEx {
  @SuppressWarnings("CallToPrintStackTrace")
  public static void main(String[] args) {
    long time1 = System.nanoTime();
    long sum = 0;
    for (long i = 0 ; i <= 1234567890L ; i++) sum += i;
    long time2 = System.nanoTime();

    Duration d = Duration.ofNanos(time2 - time1);
    System.out.printf("1 ~ 1234567890 : %s (%d.%09d sec)%n", sum, d.getSeconds(), d.getNano());

    System.out.println("----------------");

    try {
      InputStreamReader isr = new InputStreamReader(System.in);
      while (true) {
        System.out.print("Type> ");
        char ic = (char) isr.read();
        if (ic == '.') break;
        System.out.printf("%1$c (%1$d)%n", (int) ic);
        while (isr.ready()) {
          char nc = (char) isr.read();
          if (nc != '\n' && nc != '\r') break;
        }
      }
    } catch (Exception e) { e.printStackTrace(); }

    System.out.println("----------------");

    try {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      System.out.print("Type> ");
      System.out.println(br.readLine());
    } catch (Exception e) { e.printStackTrace(); }
  }
}
