package study;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "study-root", urlPatterns = {"/study"})
public class StudyMainServlet extends HttpServlet {
  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html;charset=utf-8");

    PrintWriter w = response.getWriter();
    w.println("<!DOCTYPE html><html>");
    w.println("<head><title>STUDY</title></head>");
    w.println("<body><h1>HELLO WORLD!</h1><p>This is study root.</p></body>");
    w.println("</html>");
    w.close();
  }
}
