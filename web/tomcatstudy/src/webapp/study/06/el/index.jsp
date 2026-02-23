<%@ page import="java.util.Collections" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
  <title>Expression Language</title>
</head>
<body>
<% request.setAttribute("name", "홍길동"); %>
<p><code>\${car.name}</code>: 즉시 연산<br><code>\#{car.name}</code>: 지연 연산</p>
<hr>
<%
  var headers = Collections.list(request.getHeaderNames());
  out.print("<table>");
  out.print("<tr><th colspan=\"2\">헤더 정보</th></tr>");
  for (String s : headers) out.print("<tr><th>" + s + "</th><td>" + request.getHeader(s) + "</td></tr>");
  out.print("</table>");
%>
<p>요청 URI: ${pageContext.request.requestURI}<br>request의 name 속성: ${requestScope.name}<br>param의 code 속성: ${param.code}</p>
</body>
</html>
