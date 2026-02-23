<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>RequestDispatcher</title>
</head>
<body>
<p>페이지 속성: ${pageScope.get("test")}</p> <!-- N/A -->
<p>요청 속성: ${requestScope.get("test")}</p> <!-- Available only with forward/include -->
<p>세션 속성: ${sessionScope.get("test")}</p>
<p>앱 속성: ${applicationScope.get("test")}</p>
<%
  out.println("<p>페이지에 출력</p>");
  System.out.println("콘솔에 출력");
%>
</body>
</html>
