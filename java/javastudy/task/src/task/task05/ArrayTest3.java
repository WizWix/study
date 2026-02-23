package task.task05;

public class ArrayTest3 {
  public static void main(String[] args) {
    String[] cities = { "서울", "대구", "춘천", "울산", "광주", "천안" };
    String[] nations = { "대한민국", "미국", "영국", "일본", "프랑스" };

    for (int i = 0 ; i < cities.length ; i++) System.out.printf("cities[%d] = %s%n", i, cities[i]);
    for (int i = 0 ; i < nations.length ; i++) System.out.printf("nations[%d] = %s%n", i, nations[i]);
  }
}
