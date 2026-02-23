package study.ch09_nested.s02_anon;

import helper.ext.StringExtension;
import lombok.experimental.ExtensionMethod;

@ExtensionMethod(StringExtension.class)
class Person {
  void wake() { "Wake up at 7 AM".println(); }
}

@ExtensionMethod(StringExtension.class)
class Anon {
  // anon instance to field
  final Person p1 = new Person() {
    @Override
    void wake() {
      "Wake up at 6 AM".println();
      work();
    }

    void work() { "Go to work".println(); }
  };

  void m1() {
    // anon instance to local var
    Person p2 = new Person() {
      @Override
      void wake() {
        "Wake up at 7 AM".println();
        walk();
      }

      void walk() { "Take a walk".println(); }
    };

    // use local var
    p2.wake();
  }

  void m2(Person p) { p.wake(); }
}

@ExtensionMethod(StringExtension.class)
public class PersonEx {
  public static void main(String[] args) {
    Anon a1 = new Anon();
    // anon object field
    a1.p1.wake();
    "================".println();
    // anon object local var
    a1.m1();
    "================".println();
    // anon object parameter
    a1.m2(new Person() {
      @Override
      void wake() {
        "Wake up at 8 AM".println();
        study();
      }

      void study() { "Do study".println(); }
    });
    "================".println();
    main2();
  }

  private static void main2() {
    Anon a2 = new Anon();
    "================".println();
    Person p = new Person();
    p.wake();
    "================".println();
    Person p2 = new Person() {
      @Override
      void wake() {
        "Wake up at 11 AM".println();
        // no need to declare another method, so merge it!
        "Oops".println();
      }
    };
    p2.wake();
    "================".println();
    a2.m2(new Person() {
      void wake() { "Wake up at 1 PM".println(); }
    });
  }
}
