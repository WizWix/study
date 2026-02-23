<%@ page trimDirectiveWhitespaces="true" %>
<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page import="helper.ext.StringExtension" %>
<%@ page contentType="text/plain;charset=UTF-8" pageEncoding="UTF-8" %>
<%
  if (!request.getMethod().equals("POST")) {
    out.println("If you are seeing this, something went wrong.");
    return;
  }

  String id = request.getParameter("id");
  String pw = request.getParameter("pw");
  if (!StringExtension.isValid(id) || !StringExtension.isValid(pw)) {
    HttpServletExtension.setErrorMessage(response, 400, "ID나 PW가 비었습니다.");
    return;
  }

  // This uses session because redirection can't have POST body
  /*
  if (id.equals("admin") && pw.equals("1234")) {
    session.setAttribute("id", id);
    session.setAttribute("pw", pw);
    response.sendRedirect("../admin.jsp");
  } else {
    session.setAttribute("id", id);
    session.setAttribute("pw", pw);
    response.sendRedirect("../user.jsp");
  }
  */
  if (id.equals("admin") && pw.equals("1234")) {
    request.getRequestDispatcher("admin.jsp").forward(request, response);
  } else {
    request.getRequestDispatcher("user.jsp").forward(request, response);
  }
%>
