<%@ page import="helper.util.JDBCHelper" %>
<%@ page import="task.task06.Employee" %>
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
  <title>Employees</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
</head>
<body>
<%
  ArrayList<Employee> el = new ArrayList<>();
  try (var con = JDBCHelper.GetOracleConnection("javalink", "javalink")) {
    var ps = con.prepareStatement("SELECT ID, NAME, SALARY, DEPTNO FROM JAVALINK.EMP");
    var rs = ps.executeQuery();
    while (rs.next()) {
      int id = rs.getInt(1);
      String name = rs.getString(2);
      int salary = rs.getInt(3);
      int deptno = rs.getInt(4);
      el.add(new Employee(id, name, salary, deptno));
    }
  } catch (SQLException e) {
    out.println(e.getMessage());
    return;
  }
  if (el.isEmpty()) {
    out.println("<p>Employee Table is empty!</p>");
    return;
  }
  Collections.sort(el);
%>
<table>
  <tr>
    <th>ID</th>
    <th>이름</th>
    <th>연봉</th>
    <th>부서번호</th>
  </tr>
  <%
    for (Employee e : el) out.println("<tr><td>%s</td><td>%s</td><td>%s</td><td>%s</td></tr>".formatted(e.id, e.name, e.salary, e.deptno));
  %>
</table>
</body>
</html>
