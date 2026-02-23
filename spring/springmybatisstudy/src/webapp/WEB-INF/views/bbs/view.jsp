<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BBS Content View</title>
  <link rel="stylesheet" href="<c:url value="/resources/_style/base.css"/>"/>
</head>
<body>
<table>
  <tr>
    <th>작성자</th>
    <td>${item.mWriter}</td>
  </tr>
  <tr>
    <th>내용</th>
    <td>${item.mContent}</td>
  </tr>
</table>
</body>
</html>
