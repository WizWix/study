package study.ch07_inherit.s02_poly;

public class Tire {
  public final int maxRot;
  public final String location;
  public int accRot;

  public Tire(final String location, final int maxRot) {
    this.location = location;
    this.maxRot = maxRot;
  }

  @SuppressWarnings("BooleanMethodIsAlwaysInverted")
  public boolean roll() {
    ++accRot;
    if (accRot < maxRot) {
      System.out.printf("%s Tire: %s%n", location, (maxRot - accRot));
      return true;
    } else {
      System.out.printf("****** %s Tire punk ******%n", location);
      return false;
    }
  }
}

class HanhookTire extends Tire {
  public HanhookTire(final String location, final int maxRot) { super(location, maxRot); }

  @Override
  public boolean roll() {
    ++accRot;
    if (accRot < maxRot) {
      System.out.printf("%s HankookTire: %s%n", location, (maxRot - accRot));
      return true;
    } else {
      System.out.printf("****** %s HankookTire punk ******%n", location);
      return false;
    }
  }
}

class KumhoTire extends Tire {
  public KumhoTire(final String location, final int maxRot) { super(location, maxRot); }

  @Override
  public boolean roll() {
    ++accRot;
    if (accRot < maxRot) {
      System.out.printf("%s KumhoTire: %s%n", location, (maxRot - accRot));
      return true;
    } else {
      System.out.printf("****** %s KumhoTire punk ******%n", location);
      return false;
    }
  }
}
