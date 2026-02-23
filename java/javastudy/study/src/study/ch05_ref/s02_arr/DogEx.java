package study.ch05_ref.s02_arr;

public class DogEx {
  public static void main(String[] args) {
    Dog d1 = new Dog("워리", "불독");
    Dog d2 = new Dog("진도개", "진도");
    Dog d3 = new Dog("풍산개", "풍산");

    Dog[] ds = { d1, d2, d3 };

    for (int i = 0 ; i < 3 ; i++) System.out.println(ds[i]);
    for (Dog d : ds) System.out.println(d);
  }
}

record Dog(String name, String kind) {
  public Dog() {
    this("", "");
  }

  @Override
  public String toString() { return String.format("Dog[name=%s][kind=%s]", this.name, this.kind); }
}
