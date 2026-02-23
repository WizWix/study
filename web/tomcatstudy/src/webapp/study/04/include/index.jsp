<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Include Test</title>
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
</head>
<body>
<table>
  <tr>
    <th>제품번호</th>
    <td>연필123</td>
  </tr>
  <tr>
    <th>가격</th>
    <td>10000</td>
  </tr>
</table>
<p style="font-size: 10px; line-height: 1">Before include</p>
<jsp:include page="inclusion.jsp">
  <jsp:param name="type" value="연필"/>
  <jsp:param name="aspect" value="HB"/>
</jsp:include>
<p style="font-size: 10px; line-height: 1">After include</p>
</body>
</html>
