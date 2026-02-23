package task.task03;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;

@WebServlet(name = "task-03-dogchice", urlPatterns = {"/task/03/result"})
public class DogChoiceServlet extends HttpServlet {
  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) {
    response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
  }

  @Override
  public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    response.setContentType("text/html;charset=utf-8");
    request.setCharacterEncoding("utf-8");

    var dogs = Arrays.asList(request.getParameterValues("dog"));
    System.out.println(dogs);

    String poodle = dogs.contains("푸들") ? "<img src=\"img/pu.jpg\">" : "";
    String jindo = dogs.contains("진돗개") ? "<img src=\"img/jin.jpg\">" : "";
    String pungsan = dogs.contains("풍산개") ? "<img src=\"img/pung.jpg\">" : "";
    String sapsaree = dogs.contains("삽살개") ? "<img src=\"img/sap.jpg\">" : "";

    var w = response.getWriter();
    w.println("<!DOCTYPE html><html>");
    w.println("<head><title>Dog Chice Result</title></head>");
    w.println("<body style=\"background-color: black\">" + poodle + jindo + pungsan + sapsaree + "</body>");
    w.println("</html>");
    w.close();
  }
}
