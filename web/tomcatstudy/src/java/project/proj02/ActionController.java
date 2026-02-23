package project.proj02;

import helper.ext.HttpServletExtension;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

// do not use @WebServlet here
public class ActionController extends HttpServlet {
  public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    // No GET
    HttpServletExtension.setErrorMessage(resp, HttpServletResponse.SC_BAD_REQUEST, "GET method isn't allowed.");
  }

  public void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    String uri = req.getRequestURI().substring("/proj/02/".length());
    //noinspection SwitchStatementWithTooFewBranches
    switch (uri) {
      case "delete.do" -> {
        int id = Integer.parseInt(req.getParameter("id"));
        boolean isSuccess = Database.getInstance().deleteArticle(id);
        String msg = isSuccess ? "게시글이 삭제되었습니다." : "게시글을 삭제하는 데 실패했습니다.";
        try {
          resp.setContentType("application/json;charset=UTF-8");
          var out = resp.getWriter();
          out.write("{\"success\": %s, \"message\": \"%s\"}".formatted(isSuccess, msg));
          out.close();
        } catch (IOException e) {
          System.err.println(e.getMessage());
        }
      }
    }
  }

  public void doPost(HttpServletRequest req, HttpServletResponse resp) {
    String uri = req.getRequestURI().substring("/proj/02/".length());
    switch (uri) {
      case "new.do" -> {
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        String content = req.getParameter("content");
        String msg = Database.getInstance().newArticle(title, author, content) ? "게시글이 성공적으로 등록되었습니다." : "게시글을 등록하는 데 실패했습니다.";
        try {
          resp.setContentType("text/html;charset=UTF-8");
          var out = resp.getWriter();
          out.write("<!DOCTYPE html><html><body><script>alert('" + msg + "');window.location.href='./'</script></body></html>");
          out.close();
        } catch (IOException e) {
          System.err.println(e.getMessage());
        }
      }
      case "reply.do" -> {
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        String content = req.getParameter("content");
        int id = Integer.parseInt(req.getParameter("repRoot"));
        String msg = Database.getInstance().newArticle(title, author, content, id) ? "게시글이 성공적으로 등록되었습니다." : "게시글을 등록하는 데 실패했습니다.";
        try {
          resp.setContentType("text/html;charset=UTF-8");
          var out = resp.getWriter();
          out.write("<!DOCTYPE html><html><body><script>alert('" + msg + "');window.location.href='./'</script></body></html>");
          out.close();
        } catch (IOException e) {
          System.err.println(e.getMessage());
        }
      }
      case "update.do" -> {
        int id = Integer.parseInt(req.getParameter("id"));
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        String content = req.getParameter("content");
        String msg = Database.getInstance().updateArticle(id, title, content) ? "게시글을 성공적으로 갱신했습니다." : "게시글을 갱신하는 데 실패했습니다.";
        try {
          resp.setContentType("text/html;charset=UTF-8");
          var out = resp.getWriter();
          out.write("<!DOCTYPE html><html><body><script>alert('" + msg + "');window.location.href='./'</script></body></html>");
          out.close();
        } catch (IOException e) {
          System.err.println(e.getMessage());
        }
      }
    }
  }
}
