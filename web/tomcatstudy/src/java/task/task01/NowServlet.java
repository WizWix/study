package task.task01;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

@WebServlet(name = "task-01-now", value = "/task/01/now")
public class NowServlet extends HttpServlet {
  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html;charset=utf-8");

    Date now = new Date();

    PrintWriter w = response.getWriter();
    w.println("<!DOCTYPE html><html>");
    w.println("<head>");
    w.println("<meta http-equiv=\"refresh\" content=\"1\">");
    w.println("<title>Current Time Servlet</title>");
    w.println("</head>");
    w.println("<p>서블릿 생성 현재 시각: " + now + "</p>");
    w.println("</body></html>");
    w.close();
  }
}
