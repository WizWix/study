package task.task07.p3;

import java.util.ArrayList;
import java.util.StringTokenizer;

enum Weather {
  CLEAR("맑음"), CLOUDY("흐림"), RAIN("비"), SNOW("눈");

  private final String w;

  Weather(String w) { this.w = w; }

  public static Weather from(String s) {
    for (Weather w : Weather.values()) if (w.w.equals(s)) return w;
    throw new IllegalArgumentException("No enum constant for string " + s);
  }

  public String toString() { return this.w; }
}

enum WindDirection {
  EAST("동풍"), SOUTHEAST("남동풍"), SOUTH("남풍"), SOUTHWEST("남서풍"), WEST("서풍"), NOTRHWEST("북서풍"), NORTH("북풍"),
  NORTHEAST("북동풍");

  private final String w;

  WindDirection(String w) { this.w = w; }

  public static WindDirection from(String s) {
    for (WindDirection w : WindDirection.values()) if (w.w.equals(s)) return w;
    throw new IllegalArgumentException("No enum constant for string " + s);
  }

  public String toString() { return this.w; }
}

class WeatherCollection {
  public static final ArrayList<WeatherData> data = new ArrayList<>();

  public static void add(String s) {
    StringTokenizer st = new StringTokenizer(s);
    // city weather temperature rain humidity dust windDirection
    if (st.countTokens() != 7) throw new RuntimeException("Invalid length of String");

    String city = st.nextToken();
    Weather weather = Weather.from(st.nextToken());
    int temperature = Integer.parseInt(st.nextToken());
    int rain = Integer.parseInt(st.nextToken());
    int humidity = Integer.parseInt(st.nextToken());
    double dust = Double.parseDouble(st.nextToken());
    WindDirection windDirection = WindDirection.from(st.nextToken());

    WeatherData wd = new WeatherData(city, weather, temperature, rain, humidity,
                                     new WeatherDataDetail(dust, windDirection));
    data.add(wd);
  }
}

public class WeatherMain {
  public static void main(String[] args) {
    String[] w = { "서울 비 10 5 80 0.5 남풍",
                   "대전 흐림 12 1 60 0.6 서풍",
                   "대구 맑음 18 0 40 1.2 남서풍",
                   "부산 맑음 20 1 30 0.8 남동풍",
                   "광주 비 16 20 90 0.1 북풍",
                   "강릉 눈 -2 80 60 0.25 동풍",
                   "제주 맑음 22 5 60 0.01 남서풍"
    };

    for (String s : w) WeatherCollection.add(s);

    boolean run = true;
    while (run) {
      System.out.println("-------------------");
      System.out.println("1. 날씨 검색, 2. 종료");
      System.out.println("-------------------");
      System.out.print("선택> ");
      int sel = Util.getInt();

      if (sel == 1) {
        System.out.print("도시명> ");
        String input = Util.getStr();
        boolean sResult = false;
        WeatherData wd = null;
        for (WeatherData d : WeatherCollection.data) {
          if (d.city().contains(input)) {
            wd = d;
            sResult = true;
            break;
          }
        }
        if (sResult) {
          System.out.println("------------------------");
          System.out.println("1. 간단 정보, 2. 상세 정보");
          System.out.println("------------------------");
          System.out.print("선택> ");
          int sel2 = Util.getInt();
          if (sel2 == 1) System.out.println(wd.info(true));
          else if (sel2 == 2) System.out.println(wd.info(false));
        } else System.out.println("해당하는 도시가 없습니다.");
      } else if (sel == 2) run = false;
    }
  }
}

record WeatherData(String city, Weather weather, int temperature, int rain, int humidity, WeatherDataDetail detail) {

  public String info(final boolean isSimple) {
    String basic = "%s: %s, %s˚C, 강수량 %s, 습도 %s%n".formatted(this.city, this.weather, this.temperature, this.rain,
                                                             this.humidity);
    return isSimple ? basic : "%s, %s%n".formatted(basic, this.detail.info());
  }
}

record WeatherDataDetail(double dust, WindDirection windDirection) {

  public String info() { return "미세먼지농도 %s, 풍향 %s".formatted(this.dust, this.windDirection); }
}
