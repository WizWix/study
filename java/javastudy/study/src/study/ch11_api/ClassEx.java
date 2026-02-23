package study.ch11_api;

import study.ch10_exception.ExceptionEx;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class ClassEx {
  public static void main(String[] args) {
    Class<?> c = ObjectEx.class;
    System.out.println(c.getName());
    System.out.println(c.getSimpleName());
    System.out.println(c.getPackage().getName());

    System.out.println("----------------");

    try {
      URL fileUrl = ExceptionEx.class.getResource("some.txt");
      String filePath = Objects.requireNonNull(fileUrl).getPath();
      try (BufferedReader br = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
        // FileNotFoundException: some.txt (지정된 파일을 찾을 수 없습니다)
        System.out.println(br.readLine());
        System.out.println(br.readLine());
        System.out.println(br.readLine());
        System.out.println(br.readLine());
        System.out.println(br.readLine());
      } catch (IOException e) {
        // noinspection CallToPrintStackTrace
        e.printStackTrace();
      }
    } catch (Exception e) {
      // noinspection CallToPrintStackTrace
      e.printStackTrace();
    }

    System.out.println("----------------");
  }
}
