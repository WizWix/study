package study.ch01_servlet_review;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(urlPatterns = "/study/01/hello")
public class HelloServlet extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
    var d = new SimpleDateFormat("yyyy년 MM월 dd일 HH:mm:ss").format(new Date());
    // 2025년 12월 02일 10:10:31
    req.setAttribute("serverTime", d);
    // Don't use URL path because it will be intercepted by RootController
    // Use file path!
    req.getRequestDispatcher("/WEB-INF/views/index.jsp").include(req, resp);
  }
}
