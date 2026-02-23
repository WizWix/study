package project.proj02;

import lombok.Getter;
import oracle.jdbc.OracleTypes;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@SuppressWarnings({"DuplicatedCode", "UnnecessaryLocalVariable"})
public class Database {
  @Getter
  private static final Database instance = new Database();
  private DataSource ds;

  private Database() {
    try {
      Context initCtx = new InitialContext();
      ds = (DataSource) initCtx.lookup("java:comp/env/JDBC/Oracle");
    } catch (NamingException e) {
      System.err.println(e.getMessage());
    }
  }

  public boolean newArticle(String title, String author, String content) {
    String sql = "INSERT INTO JAVALINK.BOARD(ID, AUTHOR, TITLE, CONTENT) VALUES(JAVALINK.BOARD_ID_SEQ.NEXTVAL, ?, ?, ?)";
    try (var c = ds.getConnection(); var ps = c.prepareStatement(sql)) {
      ps.setString(1, author);
      ps.setString(2, title);
      ps.setString(3, content);
      if (ps.executeUpdate() > 0) return true;
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return false;
  }

  public boolean newArticle(String title, String author, String content, int repRoot) {
    String sql = "INSERT INTO JAVALINK.BOARD(ID, AUTHOR, TITLE, CONTENT, REPROOT) VALUES(JAVALINK.BOARD_ID_SEQ.NEXTVAL, ?, ?, ?, ?)";
    try (var c = ds.getConnection(); var ps = c.prepareStatement(sql)) {
      ps.setString(1, author);
      ps.setString(2, title);
      ps.setString(3, content);
      ps.setInt(4, repRoot);
      if (ps.executeUpdate() > 0) return true;
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return false;
  }

  public boolean updateArticle(int id, String title, String content) {
    String sql = "UPDATE JAVALINK.BOARD SET TITLE=?, CONTENT=? WHERE ID=?";
    try (var c = ds.getConnection(); var ps = c.prepareStatement(sql)) {
      ps.setString(1, title);
      ps.setString(2, content);
      ps.setInt(3, id);
      if (ps.executeUpdate() > 0) return true;
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return false;
  }

  public boolean deleteArticle(int id) {
    String sql = "DELETE FROM JAVALINK.BOARD WHERE ID=?";
    try (var c = ds.getConnection(); var ps = c.prepareStatement(sql)) {
      ps.setInt(1, id);
      if (ps.executeUpdate() > 0) return true;
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return false;
  }

  public Board getArticle(int articleId) {
    String sql = "{ call JAVALINK.BOARD_GET_ROW(?, ?) }";
    try (var c = ds.getConnection(); var cs = c.prepareCall(sql)) {
      cs.setInt(1, articleId);
      cs.registerOutParameter(2, OracleTypes.CURSOR);
      cs.execute();
      var rs = (ResultSet) cs.getObject(2);
      if (rs.next()) {
        int id = rs.getInt("ID");
        String author = rs.getString("AUTHOR");
        String title = rs.getString("TITLE");
        String content = rs.getString("CONTENT");
        Date writeDate = new Date(rs.getDate("WRITEDATE").getTime());
        int readCnt = rs.getInt("READCNT");
        int repRoot = rs.getInt("REPROOT");
        int repStep = rs.getInt("REPSTEP");
        var b = new Board(id, author, title, content, writeDate, readCnt, repRoot, repStep);
        //System.out.println(b);
        return b;
      }
    } catch (SQLException e) {
      System.err.println(e.getMessage());
      for (var s : e.getStackTrace()) System.err.println(s.toString());
    }
    return null;
  }

  public String getTitle(int id) {
    String sql = "SELECT TITLE FROM JAVALINK.BOARD WHERE ID=?";
    try (var c = ds.getConnection(); var ps = c.prepareStatement(sql)) {
      ps.setInt(1, id);
      var rs = ps.executeQuery();
      if (rs.next()) return rs.getString(1);
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return null;
  }

  public List<Board> listArticles() {
    var list = new ArrayList<Board>();
    if (ds == null) {
      System.err.println("DataSource is null");
      return list;
    }

    String sql = "SELECT ID, AUTHOR, TITLE, CONTENT, WRITEDATE, READCNT, REPROOT, REPSTEP FROM JAVALINK.BOARD";
    try (var c = ds.getConnection(); var ps = c.prepareStatement(sql); var rs = ps.executeQuery()) {
      while (rs.next()) {
        int id = rs.getInt("ID");
        String author = rs.getString("AUTHOR");
        String title = rs.getString("TITLE");
        String content = rs.getString("CONTENT");
        Date writeDate = new Date(rs.getDate("WRITEDATE").getTime());
        int readCnt = rs.getInt("READCNT");
        int repRoot = rs.getInt("REPROOT");
        int repStep = rs.getInt("REPSTEP");
        list.add(new Board(id, author, title, content, writeDate, readCnt, repRoot, repStep));
      }
    } catch (SQLException e) {
      System.err.println(e.getMessage());
    }
    return buildThreadedList(list);
  }

  private List<Board> buildThreadedList(List<Board> flat) {
    Map<Integer, List<Board>> children = new HashMap<>();
    List<Board> roots = new ArrayList<>();

    for (Board b : flat) {
      int parent = b.getRepRoot();
      if (parent == 0) roots.add(b);
      else children.computeIfAbsent(parent, k -> new ArrayList<>()).add(b);
    }

    Comparator<Board> cmp = Comparator.comparing(Board::getId);
    roots.sort(cmp);
    for (List<Board> ch : children.values()) ch.sort(cmp);

    List<Board> ordered = new ArrayList<>();
    for (Board b : roots) depthFirstAppend(b, children, ordered, 0);
    return ordered;
  }

  private void depthFirstAppend(Board b, Map<Integer, List<Board>> children, List<Board> out, int depth) {
    if (b.getRepStep() == 0) b.setRepStep(depth);
    out.add(b);
    List<Board> ch = children.get(b.getId());
    if (ch != null) for (Board c : ch) depthFirstAppend(c, children, out, depth + 1);
  }
}
