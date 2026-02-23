<%@ page trimDirectiveWhitespaces="true" %>
<%@ page import="helper.ext.StringExtension" %>
<%@ page import="helper.util.JDBCHelper" %>
<%@ page import="java.sql.SQLException" %>
<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
  String id = request.getParameter("id");
  if (!StringExtension.isInteger(id)) {
    HttpServletExtension.setErrorMessage(response, 400, "ID 값이 필요합니다.");
    return;
  }
  int iid = Integer.parseInt(id);

  String title;
  String publisher;
  int price;

  try (var conn = JDBCHelper.GetOracleConnection("madang", "madang")) {
    var ps = conn.prepareStatement("SELECT BOOKNAME, PUBLISHER, PRICE FROM MADANG.BOOK WHERE BOOKID=?");
    ps.setInt(1, iid);
    var rs = ps.executeQuery();
    if (rs.next()) {
      title = rs.getString(1);
      publisher = rs.getString(2);
      price = rs.getInt(3);
    } else {
      HttpServletExtension.setErrorMessage(response, 400, "해당하는 ID의 책이 없습니다.");
      return;
    }
  } catch (SQLException e) {
    HttpServletExtension.setErrorMessage(response, 500, e.getMessage());
    return;
  }
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Book View</title>
  <link rel="stylesheet" type="text/css" href="../style/base.css"/>
</head>
<body>
<table>
  <tr>
    <th>책 제목</th>
    <td><%= title %>
    </td>
  </tr>
  <tr>
    <th>출판사</th>
    <td><%= publisher %>
    </td>
  </tr>
  <tr>
    <th>가격</th>
    <td><%= price %>
    </td>
  </tr>
</table>
</body>
</html>
