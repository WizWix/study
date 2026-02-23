package study.study01;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

@WebServlet(name = "study-01-now", value = "/study/01/now")
public class NowServlet extends HttpServlet {
  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html;charset=utf-8");

    // 1
    Date now = new Date();
    // 2
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy년 MM월 dd일 HH시 mm분 ss초");
    // 3
    Calendar c = Calendar.getInstance();
    String time = "%s시 %s분 %s초".formatted(c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), c.get(Calendar.SECOND));
    // 4

    PrintWriter w = response.getWriter();
    w.println("<!DOCTYPE html><html>");
    w.println("<head>");
    w.println("<meta http-equiv=\"refresh\" content=\"1\">");
    w.println("<title>Current Time Servlet</title>");
    w.println("</head>");
    w.println("<body><h1>Current Time Servlet</h1>");
    w.println("<p>Current Time 01: " + now + "</p>");
    w.println("<p>Current Time 02: " + sdf.format(now) + "</p>");
    w.println("<p>Current Time 03: " + time + "</p>");
    w.println("</body></html>");
    w.close();
  }
}
