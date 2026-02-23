package study.ch11_api;

import helper.ext.PrintStreamExtension;
import helper.ext.StringExtension;
import lombok.experimental.ExtensionMethod;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

@ExtensionMethod({ PrintStreamExtension.class, StringExtension.class })
public class DateCalEx {
  public static void main(String[] args) {
    // https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/text/SimpleDateFormat.html
    Date d = new Date();
    System.out.println(d);
    System.out.println(new SimpleDateFormat("G yyyy년 L월 d일 a h시 m분 s초 (z)").format(d));

    System.out.printSep('=');

    Calendar c = Calendar.getInstance();

    int year = c.get(Calendar.YEAR);
    int month = c.get(Calendar.MONTH) + 1;
    int day = c.get(Calendar.DAY_OF_MONTH);
    String weekdayStr = switch (c.get(Calendar.DAY_OF_WEEK)) {
      case Calendar.MONDAY -> "월요일";
      case Calendar.TUESDAY -> "화요일";
      case Calendar.WEDNESDAY -> "수요일";
      case Calendar.THURSDAY -> "목요일";
      case Calendar.FRIDAY -> "금요일";
      case Calendar.SATURDAY -> "토요일";
      case Calendar.SUNDAY -> "일요일";
      default -> throw new IllegalArgumentException("Invalid Weekday");
    };

    String apStr = switch (c.get(Calendar.AM_PM)) {
      case Calendar.AM -> "오전";
      case Calendar.PM -> "오후";
      default -> throw new IllegalArgumentException("Invalid AM/PM");
    };
    int hour = c.get(Calendar.HOUR);
    int minute = c.get(Calendar.MINUTE);
    int second = c.get(Calendar.SECOND);

    "%s년 %s월 %s일 %s".formatted(year, month, day, weekdayStr).println();
    "%s %s시 %s분 %s초".formatted(apStr, hour, minute, second).println();

    System.out.printSep('=');

    System.out.println(new SimpleDateFormat("yyyy년 MM월 dd일 E요일 a h시 m분").format(d));
    System.out.printf("%s년 %s월 %s일 %s %s %s시 %s분%n", year, month, day, weekdayStr, apStr, hour, minute);
  }
}
