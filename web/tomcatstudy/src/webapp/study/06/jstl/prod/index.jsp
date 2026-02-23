<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" type="text/css" href="../../../../_style/base.css"/>
  <title>Title</title>
</head>
<body>
<c:set var="code" scope="request">a123</c:set>
<c:set var="name" scope="request">온도계</c:set>
<c:set var="price" scope="request">1000</c:set>
<jsp:forward page="result.jsp">
  <jsp:param name="user" value="홍길동" />
</jsp:forward>
</body>
</html>
