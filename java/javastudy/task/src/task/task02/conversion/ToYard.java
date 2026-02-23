package task.task02.conversion;

public class ToYard {
  final static double meter = 100.785;

  public static void main(String[] args) {
    System.out.printf("Meter: %f, Yard: %f%n", ToYard.meter, ToYard.toYard());
  }

  public static double toYard() {
    return ToYard.meter * 1.0936;
  }
}
