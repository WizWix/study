<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Various attribute test</title>
</head>
<body>
<%
  pageContext.setAttribute("pageContext1", "pageContext value"); // 같은 페이지
  request.setAttribute("request1", "request value"); // forward, include를 통해 다른 페이지와도 공유
  session.setAttribute("session1", "session value"); // 같은 브라우저
  application.setAttribute("application1", "application value"); // 서버 전체
%>
<p>
<%= pageContext.getAttribute("pageContext1") %><br>
<%= request.getAttribute("request1") %><br>
<%= session.getAttribute("session1") %><br>
<%= application.getAttribute("application1") %><br>
<hr>
<p>
${pageScope.pageContext1}<br>
${requestScope.request1}<br>
${sessionScope.session1}<br>
${applicationScope.application1}<br>
</body>
</html>
