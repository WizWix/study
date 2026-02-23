<%@ page import="helper.util.JDBCHelper" %>
<%@ page import="task.task04.Book" %>
<%@ page import="java.lang.String" %>
<%@ page import="java.sql.SQLException" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Collections" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Book List</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
</head>
<body>
<%
  ArrayList<Book> bl = new ArrayList<>();
  try (var conn = JDBCHelper.GetOracleConnection("madang", "madang")) {
    var ps = conn.prepareStatement("SELECT BOOKID, BOOKNAME, PUBLISHER, PRICE FROM MADANG.BOOK");
    var rs = ps.executeQuery();
    while (rs.next()) {
      int id = rs.getInt(1);
      String title = rs.getString(2);
      String publisher = rs.getString(3);
      int price = rs.getInt(4);
      bl.add(new Book(id, title, publisher, price));
    }
  } catch (SQLException e) {
    out.println(e.getMessage());
    return;
  }
  if (bl.isEmpty()) {
    out.println("<p>Book list is empty!</p>");
    return;
  }
  Collections.sort(bl);
%>
<table>
  <tr>
    <th>ID</th>
    <th>책 제목</th>
    <th>출판사</th>
    <th>가격</th>
  </tr>
  <%
    for (Book b : bl) {
      out.println("<tr><td>%1$s</td><td><a href=\"bookview.jsp?id=%1$s\">%2$s</a></td><td>%3$s</td><td>%4$s</td></tr>".formatted(b.id, b.title, b.publisher, b.price));
    }
  %>
</table>
</body>
</html>
