<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>BBS List</title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<form:form modelAttribute="cdto">
  <table>
    <tr>
      <th>작성자</th>
      <td><form:input path="mWriter"/></td>
    </tr>
    <tr>
      <th>내용</th>
      <td><form:input path="mContent"/></td>
    </tr>
    <tr>
      <td colspan="2">
        <input type="submit" value="입력"/>
        <button onclick="location.href='/bbs/list'">목록 보기</button>
      </td>
    </tr>
  </table>
</form:form>
</body>
</html>
