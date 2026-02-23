<%@ page import="java.util.Arrays" %>
<%@ page import="java.util.Enumeration" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<%--suppress HtmlRequiredTitleElement --%>
<head>
  <%
    out.println("<title>Form Result (%s)</title>".formatted(request.getMethod()));
  %>
</head>
<body>
<%
  // 01 - Normal
  String pName = request.getParameter("name");
  String pAddr = request.getParameter("addr");
  String[] pPet = request.getParameterValues("pet");
  out.println("<h3>Normal</h3>");
  out.println("<p>이름: " + pName + "<br>주소: " + pAddr + "<br>동물: " + Arrays.toString(pPet) + "</p>");

  // 02 - getParameterValues + Enumeration
  out.println("<h3>getParameterNames/Values + Enumeration</h3>");
  Enumeration<String> pete = request.getParameterNames();
  out.print("<p>");
  while (pete.hasMoreElements()) {
    String name = pete.nextElement();
    String[] values = request.getParameterValues(name);
    out.println(name + ": " + (values.length > 1 ? Arrays.toString(values) : values[0]) + "<br>");
  }
  out.println("</p>");

  // 03 - Map
  out.println("<h3>Map</h3>");
  var pets = request.getParameterMap();
  out.println("<p>");
  for (var e : pets.entrySet()) out.print(e.getKey() + ": " + Arrays.toString(e.getValue()) + "<br>");
  out.println("</p>");
%>
</body>
</html>
