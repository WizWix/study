package study.ch13_collection;

import java.io.FileReader;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class PropertiesEx {
  public static void main(String[] args) {
    Properties p = new Properties();
    try {
      String path = URLDecoder.decode(String.valueOf(PropertiesEx.class.getResource("test.properties")), StandardCharsets.UTF_8);
      p.load(new FileReader(path));
    } catch (NullPointerException | IOException ignored) {}
    System.out.println(p.getProperty("key1"));
  }
}
