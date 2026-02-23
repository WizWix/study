<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page import="java.util.Map" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<% if (!HttpServletExtension.acceptsPostOnly(request, response)) return; %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Logged In</title>
</head>
<body>
<%
  Map<String, String> accounts = Map.of("hong", "1234");

  String id = request.getParameter("id");
  String pw = request.getParameter("pw");

  if (accounts.get(id) != null && pw.equals(accounts.get(id))) {
    out.println("<p>%s으로 로그인했습니다.</p>".formatted(id));
    out.println("<p><button onclick=\"window.location.href='logout.jsp'\">로그아웃</button></p>");
    session.setAttribute("login", id);
  } else {
    out.println("<p>로그인에 실패했습니다.<p>");
    out.println("<p>유효하지 않은 계정입니다.<p>");
  }
%>
</body>
</html>
