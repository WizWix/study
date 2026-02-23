package study.ch14_stream;

import helper.util.Resource;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

public class FileIOEx {
  public static void main(String[] args) {
    System.out.println("=====");

    try (Writer w = new FileWriter(Resource.get(StreamEx.class, "test.txt"))) {
      w.write('t');
      w.write('h');
      w.write('i');
      w.write('s');
      w.write(new char[] { ' ', 'w', 'a', 's', ' ', 'a' });
      w.write(" triumph");
    } catch (IOException ignored) {}
    System.out.println();

    System.out.println("=====");

    try (Reader r = new FileReader(Resource.get(FileIOEx.class, "test.txt"))) {
      while (true) {
        int d = r.read();
        if (d == -1) break;
        System.out.print((char) d);
      }
    } catch (IOException ignored) {}
    System.out.println();

    try (Reader r = new FileReader(Resource.get(FileIOEx.class, "test.txt"))) {
      char[] buf = new char[50];
      while (true) {
        int d = r.read(buf);
        if (d == -1) break;
        for (char c : buf) System.out.print(c);
      }
    } catch (IOException ignored) {}
    System.out.println();

    System.out.println("========");
  }
}
