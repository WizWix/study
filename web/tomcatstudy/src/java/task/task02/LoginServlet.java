package task.task02;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "task-02-login", urlPatterns = {"/task/02/login"})
public class LoginServlet extends HttpServlet {
  private void showResult(HttpServletRequest request, HttpServletResponse response) {
    try {
      response.setContentType("text/html;charset=utf-8");
      request.setCharacterEncoding("utf-8");

      String id = request.getParameter("id");
      String pw = request.getParameter("pw");

      PrintWriter w = response.getWriter();
      w.println("<!DOCTYPE html><html>");
      w.println("<head><title>Form Result (%s)</title></head>".formatted(request.getMethod()));
      w.println("<body><p>ID: " + id + "<br>PW: " + pw + "</p></body>");
      w.println("</html>");
      w.close();
    } catch (IOException e) {
      // UnsupportedEncodingException is subclass of IOException
      System.err.println(e.getMessage());
    }
  }

  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) {
    showResult(request, response);
  }

  @Override
  public void doPost(HttpServletRequest request, HttpServletResponse response) {
    showResult(request, response);
  }
}
