package study.ch06_class.s05_inst_stat;

public class QuizEx {
  public static void main(String[] args) {
    ShopService a = ShopService.getInstance();
    ShopService b = ShopService.getInstance();

    // noinspection ConstantValue
    if (a == b) System.out.println("same");
    else System.out.println("different");

    System.out.println(a);
    System.out.println(b);
  }
}

class ShopService {
  @SuppressWarnings("InstantiationOfUtilityClass")
  private static final ShopService s = new ShopService();

  // mark ctor as private to make it singleton
  private ShopService() {}

  public static ShopService getInstance() {
    return s;
  }
}
