package study.ch14_stream;

import helper.util.Resource;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class StreamEx {
  public static void main(String[] args) {
    System.out.println("====");

    // Using relative path: based on 'project root'
    // Using absolute path: as-is
    try (OutputStream o = new FileOutputStream(Resource.get(StreamEx.class, "test.txt"))) {
      byte a = 84;
      byte b = 104;
      byte c = 105;
      byte[] d = { 115, 32, 119, 97, 115, 32, 97, 32, 116, 114, 105, 117, 109, 112, 104 };
      o.write(a);
      o.write(b);
      o.write(c);
      o.write(d);

      o.flush();
    } catch (IOException ignored) {}

    System.out.println("====");

    try (InputStream i = new FileInputStream(Resource.get(StreamEx.class, "test.txt"))) {
      while (true) {
        int data = i.read();
        if (data == -1) break;
        System.out.print((char) data);
      }
    } catch (IOException ignored) {}
    System.out.println();

    try (InputStream i = new FileInputStream(Resource.get(StreamEx.class, "test.txt"))) {
      byte[] buf = new byte[50];
      while (true) {
        int data = i.read(buf);
        if (data == -1) break;
        for (byte b : buf) System.out.print((char) b);
      }
    } catch (IOException ignored) {}
    System.out.println();

    System.out.println("====");
  }
}
