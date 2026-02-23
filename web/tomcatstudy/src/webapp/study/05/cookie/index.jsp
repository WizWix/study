<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Cookie Test</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<%
  // Valid Characters: alphanum + !#$%&'()*+-./:<=>?@[]^_`{|}~
  Cookie cookie = new Cookie("cookieTest", "cookieTest_Value");
  response.addCookie(cookie);
%>
<p><%= cookie.getName() %>: <%= cookie.getValue() %>
</p>
<hr>
<%
  response.addCookie(new Cookie("cookie1", "1"));
  response.addCookie(new Cookie("cookie10", "10"));
  response.addCookie(new Cookie("cookie2", "2"));
  response.addCookie(new Cookie("cookie3", "3"));
  response.addCookie(new Cookie("cookie5", "5"));
  response.addCookie(new Cookie("cookie99", "99"));
  response.addCookie(new Cookie("cookie100", "100"));

  Cookie[] cs = request.getCookies();
  // Coockie won't be available in first session
  if (cs != null && cs.length != 0) {
    out.print("<p>");
    for (var c : cs) out.println(c.getName() + ": " + c.getValue() + "<br>");
    out.println("</p>");
  } else {
    out.println("<p>Cookies are empty</p>");
  }
%>
<hr>
<%
  var cs2 = request.getCookies();
  if (cs2 != null) {
    for (var c : cs2)
      if (c.getName().equals("cookie1")) {
        // Setting value of 'cookie1' to 'cookie1_mod' will overwrite previous value ('1')
        c.setValue("cookie1_mod");
        response.addCookie(c);
      }
  }
  cs2 = request.getCookies();
  if (cs2 != null) {
    out.print("<p>");
    for (var c : cs2) out.println(c.getName() + ": " + c.getValue() + "<br>");
    out.println("</p>");
  } else {
    out.println("<p>Cookies are empty</p>");
  }
%>
</body>
</html>
