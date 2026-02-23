package study;

import helper.ext.PrintStreamExtension;
import lombok.experimental.ExtensionMethod;

import static helper.util.Typeof.withType;
import static helper.util.Wrapper.W;

@ExtensionMethod(PrintStreamExtension.class)
public class HelperEx {
  public static void main(String[] args) {
    System.out.println(withType(W(100)));
    System.out.println(withType(W(100L)));
    System.out.println(withType(W(100.0)));
    System.out.println(withType(W(100.0F)));

    System.out.printSep('=');
  }
}
