package study.ch05_ref.s01_ref;

public class PointEx {
  @SuppressWarnings("UnnecessaryLocalVariable")
  public static void main(String[] args) {
    Point p1 = new Point(10, 20);
    System.out.printf("Point1.x = %d, Point1.y = %d%n", p1.x, p1.y);
    System.out.println("------------");
    Point p2 = p1; // reference is copied (pointing to same object)
    p2.x = 30;
    p2.y = 40;
    System.out.printf("Point1.x = %d, Point1.y = %d%n", p1.x, p1.y);
    System.out.printf("Point2.x = %d, Point2.y = %d%n", p2.x, p2.y);
  }
}

class Point {
  int x, y;

  public Point() {}

  public Point(int x, int y) {
    this.x = x;
    this.y = y;
  }
}