package task.task07;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "task-07-result", urlPatterns = {"/task/07/result"})
public class MiddleServlet extends HttpServlet {
  @Override
  public void doPost(HttpServletRequest request, HttpServletResponse response) {
    try {
      response.setContentType("text/html;charset=utf-8");
      request.setCharacterEncoding("utf-8");

      String name = request.getParameter("name");
      int age = Integer.parseInt(request.getParameter("age"));

      User u = new User(name, age);

      request.setAttribute("addr", "서울시");
      request.setAttribute("tel", "000-1111-2222");
      request.setAttribute("user", u);

      // Due to this forward, I'll call this servlet as 'result' (result2 won't be visible)
      request.getRequestDispatcher("result2.jsp").forward(request, response);
    } catch (ServletException | IOException e) {
      System.err.println(e.getMessage());
    }
  }
}
