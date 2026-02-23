package task.task07.e3;

abstract class Figure {
  final int width;
  final int height;

  public Figure(final int width, final int height) {
    this.width = width;
    this.height = height;
  }

  public abstract double area();
}

class Rect extends Figure {
  public Rect(final int width, final int height) {
    super(width, height);
  }

  public double area() {
    return this.width * this.height;
  }
}

class Tri extends Figure {
  public Tri(final int width, final int height) {
    super(width, height);
  }

  public double area() {
    return (double) (this.width * this.height) / 2;
  }
}

public class FigureEx {
  public static void main(String[] args) {
    Tri t = new Tri(12, 5);
    Rect r = new Rect(4, 5);
    System.out.println("Triangle: " + t.area());
    System.out.println("Rectangle: " + r.area());
  }
}
