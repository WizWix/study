package study.ch14_stream;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.concurrent.atomic.AtomicInteger;

public class QuizEx {
  public static void main(String[] args) throws FileNotFoundException {
    String filePath = "study/src/study/ch14_stream/QuizEx.java";
    BufferedReader br = new BufferedReader(new FileReader(filePath));
    final AtomicInteger idx = new AtomicInteger(1);
    br.lines().forEach((l) -> {
      System.out.println(idx + ": " + l);
      idx.getAndIncrement();
    });
  }
}
