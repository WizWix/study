<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<!DOCTYPE html>
<html>
<head>
  <meta http-equiv="refresh" content="1">
  <title>Current time</title>
</head>
<body>
<%
  // 1
  Date now = new Date();
  // 2
  Calendar c = Calendar.getInstance();
  String time = "%s시 %s분 %s초".formatted(c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), c.get(Calendar.SECOND));
%>
<p>Current Time 01: <%= now %>
</p>
<p>Current Time 02: <%= time %>
</p>
</body>
</html>
