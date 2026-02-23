<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page import="helper.util.JDBCHelper" %>
<%@ page import="java.sql.SQLException" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
  if (!HttpServletExtension.acceptsPostOnly(request, response)) return;

  int id;
  String name;
  int salary;
  int deptno;

  try {
    id = Integer.parseInt(request.getParameter("id"));
    name = request.getParameter("name");
    salary = Integer.parseInt(request.getParameter("salary"));
    deptno = Integer.parseInt(request.getParameter("deptno"));
  } catch (NumberFormatException e) {
    HttpServletExtension.setErrorMessage(response, 500, "매개변수 해석에 실패했습니다.");
    return;
  }
  try (var con = JDBCHelper.GetOracleConnection("javalink", "javalink")) {
    var ps = con.prepareStatement("INSERT INTO JAVALINK.EMP VALUES (?, ?, ?, ?)");
    ps.setInt(1, id);
    ps.setString(2, name);
    ps.setInt(3, salary);
    ps.setInt(4, deptno);
    int r = ps.executeUpdate();
    if (r == 0) throw new SQLException("INSERT 실패");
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
  <title>Add New Employee Result</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
</head>
<body>
<p>새 직원 등록 성공</p>
<p><a href="../06/">직원 목록으로 돌아가기</a></p>
</body>
</html>
