package helper.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import project.proj02.ActionController;

import java.io.IOException;

/// Due to the limitation of Tomcat, every request that ends with `.do` will be processed in here, then redirected.
@WebServlet("*.do")
public class DoController extends HttpServlet {
  @Override
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    String uri = req.getRequestURI();
    System.out.println(uri);
    if (uri.startsWith("/proj/02/")) new ActionController().doGet(req, resp);
    else resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
  }

  @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    String uri = req.getRequestURI();
    if (uri.startsWith("/proj/02")) new ActionController().doPost(req, resp);
    else resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
  }

  @Override
  protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {}

  @Override
  protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    String uri = req.getRequestURI();
    if (uri.startsWith("/proj/02")) new ActionController().doDelete(req, resp);
    else resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
  }

  @Override
  protected void doHead(HttpServletRequest req, HttpServletResponse resp) throws IOException {}

  @Override
  protected void doOptions(HttpServletRequest req, HttpServletResponse resp) throws IOException {}
}
