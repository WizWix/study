package task.task01;

import helper.util.JDBCHelper;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
  @SuppressWarnings("CallToPrintStackTrace")
  public static void main(String[] args) {
    try (var conn = JDBCHelper.GetOracleConnection("madang", "madang")) {
      if (conn == null) {
        System.err.println("Connection not established");
        return;
      }

      System.out.println("==== TABLE LIST of MADANG ====");

      List<String> tableNames = new ArrayList<>();
      var rs = conn.getMetaData().getTables(null, "MADANG", null, new String[] { "TABLE" });
      while (rs.next()) tableNames.add(rs.getString("TABLE_NAME"));
      System.out.println(tableNames);

      var st = conn.createStatement();
      System.out.println("==== BOOK ====");
      printTable(st, "BOOK");
    } catch (SQLException e) { e.printStackTrace(); }

    try (var conn = JDBCHelper.GetOracleConnection("javalink", "javalink")) {
      System.out.println("==== GOODSINFO ====");

      var st = conn.createStatement();
      printTable(st, "GOODSINFO");
    } catch (SQLException e) { e.printStackTrace(); }
  }

  @SuppressWarnings("CallToPrintStackTrace")
  private static void printTable(Statement st, String tableName) {
    try {
      var rs = st.executeQuery("SELECT * FROM " + tableName);
      var rsmd = rs.getMetaData();
      int colNum = rsmd.getColumnCount();
      List<String> colNames = new ArrayList<>();
      Map<Integer, Integer> colWidths = new HashMap<>();

      final int MIN_WIDTH = 5;

      for (int i = 1 ; i <= colNum ; i++) {
        String name = rsmd.getColumnName(i);
        colNames.add(name);
        colWidths.put(i, Math.max(MIN_WIDTH, getDisplayWidth(name)));
      }

      List<List<String>> rows = new ArrayList<>();

      while (rs.next()) {
        List<String> row = new ArrayList<>();
        for (int i = 1 ; i <= colNum ; i++) {
          String cell = String.valueOf(rs.getObject(i));
          row.add(cell);
          int curWidth = colWidths.get(i);
          if (getDisplayWidth(cell) > curWidth) colWidths.put(i, getDisplayWidth(cell));
        }
        rows.add(row);
      }

      Runnable printSep = () -> {
        System.out.print("+");
        for (int i = 1 ; i <= colNum ; i++) {
          int width = colWidths.get(i);
          System.out.print("-".repeat(width + 2) + "+");
        }
        System.out.println();
      };

      printSep.run();

      System.out.print("|");
      for (int i = 0 ; i < colNum ; i++) {
        String colName = colNames.get(i);
        int width = colWidths.get(i + 1);
        System.out.print(" " + padRightDisplay(colName, width) + " |");
      }
      System.out.println();

      printSep.run();

      for (var row : rows) {
        System.out.print("|");
        for (int i = 0 ; i < colNum ; i++) {
          String cell = row.get(i);
          int width = colWidths.get(i + 1);
          System.out.print(" " + padRightDisplay(cell, width) + " |");
        }
        System.out.println();
      }

      printSep.run();
    } catch (SQLException e) { e.printStackTrace(); }
  }

  private static int getDisplayWidth(String s) {
    double width = 0;
    for (int i = 0 ; i < s.length() ; i++) {
      char ch = s.charAt(i);
      if (isFullWidth(ch)) width += 1.55;
      else width += 1;
    }
    return (int) width;
  }

  private static boolean isFullWidth(char ch) {
    Character.UnicodeBlock block = Character.UnicodeBlock.of(ch);
    return block == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS
      || block == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS
      || block == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A
      || block == Character.UnicodeBlock.HANGUL_SYLLABLES
      || block == Character.UnicodeBlock.HANGUL_JAMO
      || block == Character.UnicodeBlock.HIRAGANA
      || block == Character.UnicodeBlock.KATAKANA
      || block == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS;
  }

  private static String padRightDisplay(String text, int width) {
    int displayWidth = getDisplayWidth(text);
    int spaces = width - displayWidth;
    return text + " ".repeat(Math.max(0, spaces));
  }
}
