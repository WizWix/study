package study.ch01_start;

import helper.ext.PrintStreamExtension;
import helper.ext.StringExtension;
import lombok.experimental.ExtensionMethod;

import static helper.util.Wrapper.W;

@ExtensionMethod({ StringExtension.class, PrintStreamExtension.class })
public class Test {
  public static void main(String[] args) {
    // StringExtension
    "TEST".println();
    // PrintStreamExtension
    System.out.println("test", "beee");
    System.out.println(1, 2.0, 3.44F, (byte) 4, (char) 65);
    // Lombok Getter Setter on private field
    TX tx = new TX();
    tx.setX(10);
    System.out.println(tx.getA());
    // Wrapper
    Integer i = W(100);
    i.toString().println();
  }
}
