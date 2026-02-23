package task.proj01;

import task.proj01.util.Color;
import task.proj01.util.Database;

public class Main {
  public static void main(String[] args) {
    boolean keep = true;
    while (keep) keep = Menu.showMenu();
    Database.getInstance().close();
    System.out.println(Color.green + "[프로그램 종료]" + Color.reset);
  }
}
