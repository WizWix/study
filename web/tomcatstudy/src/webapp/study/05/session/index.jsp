<%@ page import="java.text.SimpleDateFormat" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%
  session.setAttribute("memberId", "hong");
  session.setAttribute("memberName", "홍길동");
%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Session Test</title>
</head>
<body>
<% var sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS"); %>
<p>세션 ID: <%= session.getId() %><br>세션 생성 시간: <%= sdf.format(session.getCreationTime()) %><br>최근 접근 시간: <%= sdf.format(session.getLastAccessedTime()) %></p>
<hr>
<p><button onclick="window.location.href='test1.jsp'">다음 페이지로</button></p>
</body>
</html>
