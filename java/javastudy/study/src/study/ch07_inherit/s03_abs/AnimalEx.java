package study.ch07_inherit.s03_abs;

import org.jetbrains.annotations.NotNull;

abstract class Animal {
  public String kind;

  public void breath() { System.out.println("Animal Breath"); }

  public abstract void sound();
}

class Dog extends Animal {
  public Dog() {
    this.kind = "포유류";
  }

  @Override
  public void sound() { System.out.println("멍멍"); }
}

class Cat extends Animal {
  public Cat() {
    this.kind = "포유류";
  }

  @Override
  public void sound() { System.out.println("애옹"); }
}

public class AnimalEx {
  public static void main(String[] args) {
    Cat c = new Cat();
    Dog d = new Dog();

    c.sound();
    d.sound();

    System.out.println("----------------");

    Animal a = new Cat();
    a.sound();
    a = new Dog();
    a.sound();

    System.out.println("----------------");

    aSound(new Cat());
    aSound(new Dog());
  }

  private static void aSound(@NotNull Animal a) { a.sound(); }
}
