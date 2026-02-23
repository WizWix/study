<%@ page import="java.lang.String" %>
<%@ page import="java.util.Arrays" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Choice Dog Result</title>
</head>
<body style="background-color: black">
<%
  request.setCharacterEncoding("utf-8");

  var dogs = Arrays.asList(request.getParameterValues("dog"));

  String poodle = dogs.contains("푸들") ? "<img src=\"img/pu.jpg\">" : "";
  String jindo = dogs.contains("진돗개") ? "<img src=\"img/jin.jpg\">" : "";
  String pungsan = dogs.contains("풍산개") ? "<img src=\"img/pung.jpg\">" : "";
  String sapsaree = dogs.contains("삽살개") ? "<img src=\"img/sap.jpg\">" : "";

  out.println(poodle + jindo + pungsan + sapsaree);
%>
</body>
</html>
