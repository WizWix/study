package study.ch05_ref.s02_arr;

import helper.util.Range;

import java.util.Arrays;
import java.util.List;

public class StudentEx {
  static final Student[] std = { new Student("h1", 20), new Student("h2", 21), new Student("h3", 22), new Student("h4", 23), new Student("h5", 24) };

  public static void main(String[] args) {
    boolean runMisc = true;

    // method 1
    System.out.println("---- Method 1 ----");
    // noinspection ForLoopReplaceableByForEach
    for (int i = 0 ; i < std.length ; i++) System.out.println(std[i]);

    // method 2
    System.out.println("---- Method 2 ----");
    for (Student s : std) System.out.println(s);

    // method 3
    System.out.println("---- Method 3 ----");
    List<Student> stdal = Arrays.stream(std).toList();
    stdal.forEach(System.out::println);

    // method 4
    System.out.println("---- Method 4 ----");
    for (int i : new Range(StudentEx.std.length))
      System.out.printf("Student[%s][%s] ", StudentEx.std[i].name, StudentEx.std[i].age);
    System.out.println();

    // misc
    // noinspection ConstantValue
    if (runMisc) misc();
  }

  private static void misc() {
    // misc 1
    System.out.println("---- Misc 1 ----");
    System.out.println(std[0].name + "-" + std[0].age);
    System.out.println(std[1].name + "-" + std[1].age);
    System.out.println(std[2].name + "-" + std[2].age);
    System.out.println(std[3].name + "-" + std[3].age);
    System.out.println(std[4].name + "-" + std[4].age);

    // misc 2
    System.out.println("---- Misc 2 ----");
    int x = 3;
    System.out.println(std[x - 1].name + "-" + std[x - 1].age);
  }
}

class Student {
  public final int age;
  public final String name;

  public Student(String name) { this(name, 999); }

  public Student(String name, int age) {
    this.name = name;
    this.age = age;
  }

  @Override
  public String toString() { return String.format("Student[name=%s][age=%d]", this.name, this.age); }
}
