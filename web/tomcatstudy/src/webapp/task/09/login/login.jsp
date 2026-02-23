<%--suppress IfStatementWithIdenticalBranches--%>
<%@ page import="jakarta.servlet.http.Cookie" %>
<%@ page import="java.util.Map" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>로그인 결과</title>
</head>
<body>
<%
  Map<String, String> accounts = Map.of(
    "hong", "1234",
    "admin", "admin"
  );

  String id = request.getParameter("id");
  String pw = request.getParameter("pw");


  if (pw.equals(accounts.get(id))) {
    response.addCookie(new Cookie("login", id));
    out.println("<p>%s로 로그인했습니다.</p>".formatted(id));
  } else {
    out.println("<p>로그인에 실패했습니다.</p>");
  }
%>
<button onclick="window.location.href='../login'">돌아가기</button>
</body>
</html>
