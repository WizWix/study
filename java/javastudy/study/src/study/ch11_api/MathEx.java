package study.ch11_api;

import helper.ext.PrintStreamExtension;
import lombok.experimental.ExtensionMethod;

import java.util.Random;

@ExtensionMethod(PrintStreamExtension.class)
public class MathEx {
  public static void main(String[] args) {
    System.out.println(Math.E);
    System.out.println(Math.PI);
    System.out.println(Math.TAU);

    System.out.printSep('=');

    System.out.println("Math.abs");
    System.out.println(Math.abs(33.3119));
    System.out.println(Math.abs(-33.3119));

    System.out.printSep('=');

    System.out.println("Math.ceil");
    System.out.println(Math.ceil(33.3));
    System.out.println(Math.ceil(-33.3));

    System.out.printSep('=');

    System.out.println("Math.floor");
    System.out.println(Math.floor(33.3));
    System.out.println(Math.floor(-33.3));

    System.out.printSep('=');

    System.out.println("Math.max, Math.min");
    System.out.println(Math.max(3113, 13909));
    System.out.println(Math.min(3113, 13909));

    System.out.printSep('=');

    System.out.println(Math.random());

    System.out.printSep('=');

    Random r1 = new Random();
    System.out.println(r1.nextInt());
    System.out.println(r1.nextInt());
    System.out.println(r1.nextInt());

    System.out.printSep();

    Random r2 = new Random();
    System.out.println(r2.nextInt());
    System.out.println(r2.nextInt());
    System.out.println(r2.nextInt());

    System.out.printSep();

    Random r3 = new Random(19);
    System.out.println(r3.nextInt());
    System.out.println(r3.nextInt());
    System.out.println(r3.nextInt());

    System.out.printSep();

    Random r4 = new Random(19);
    System.out.println(r4.nextInt());
    System.out.println(r4.nextInt());
    System.out.println(r4.nextInt());

    System.out.printSep('=');

    System.out.println(Math.rint(5.3));
    System.out.println(Math.rint(5.7));

    System.out.println(Math.round(5.3));
    System.out.println(Math.round(5.7));

    System.out.printSep('=');

    System.out.println("Dice:", (int) (Math.random() * 6) + 1);
  }
}
