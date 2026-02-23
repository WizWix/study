<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Forward Result</title>
</head>
<body>
<h2>Forward Form Result</h2>
<p>이름: <%= request.getParameter("name") %><br>나이: ${param.get("age")}<br>주소: ${param.addr}<br>전화: ${param.tel}</p>
<%
  System.out.println("name: " + request.getParameter("name"));
  System.out.println("age: " + request.getParameter("age"));
  System.out.println("addr: " + request.getParameter("addr"));
  System.out.println("tel: " + request.getParameter("tel"));
%>
</body>
</html>
