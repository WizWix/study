<%@ page import="java.util.Random"%>
<%@ page import="helper.ext.StringExtension"%>
<%@ page import="helper.ext.HttpServletExtension"%>
<%@ page contentType="text/plain;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%
  if (!HttpServletExtension.acceptsPostOnly(request, response)) return;

  String name = request.getParameter("name");
  String option = request.getParameter("option");
  if (!StringExtension.isValid(name)) {
    out.println("<p>'name'이 비었습니다.</p>");
    return;
  }
  if (!StringExtension.isValid(option)) {
    out.println("<p>'option'이 비었습니다.</p>");
    return;
  }
  name = name.trim();
  option = option.trim();

  String sel = "[메뉴를 찾을 수 없습니다]";
  if (StringExtension.isValid(option)) {
    String[] options = option.split(",");
    if (options.length > 0) {
      Random r = new Random();
      int ir = r.nextInt(options.length);
      sel = options[ir].trim().replaceAll("\"", "");
    }
  }
  out.print("<p>" + name + "님의 오늘 점심은 " + sel + " 입니다.</p>");
%>
