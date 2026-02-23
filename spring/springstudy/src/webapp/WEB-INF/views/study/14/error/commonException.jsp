<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html; charset=utf-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>에러</title>
</head>
<body>
<p>에러가 발생했습니다.</p>
<c:if test="${not empty message}">
  <p>${message}</p>
</c:if>
</body>
</html>
