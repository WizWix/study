package task.task06.e2;

record House(int price, int size, String dong, String kind) {
  // region Constructor

  public House() {
    this(100, 32, "상계동", "아파트");
  }

  public House(final int price, final int size, final String dong) {
    this(price, size, dong, "아파트");
  }

  public House(final int price, final int size) {
    this(price, size, "상계동", "아파트");
  }

  public House(final int price) {
    this(price, 32, "상계동", "아파트");
  }

  // endregion

  @Override
  public String toString() {
    return String.format("House[price=%s][size=%s][dong=%s][kind=%s]", this.price, this.size, this.dong, this.kind);
  }
}

public class HouseEx {
  public static void main(String[] args) {
    House h1 = new House();
    System.out.println(h1);
    House h2 = new House(300);
    System.out.println(h2);
    House h3 = new House(300, 40);
    System.out.println(h3);
    House h4 = new House(300, 40, "서초구");
    System.out.println(h4);
    House h5 = new House(300, 40, "서초구", "빌라");
    System.out.println(h5);
  }
}
