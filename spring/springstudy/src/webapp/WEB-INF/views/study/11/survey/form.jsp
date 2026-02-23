<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>설문조사</title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<h1>설문조사</h1>
<form:form>
  <%--suppress ELValidationInspection--%>
  <c:forEach var="q" items="${questions}" varStatus="s">
    <p>
        ${s.index + 1}. ${q.question}<br>
      <c:if test="${q.choice}">
        <c:forEach var="opt" items="${q.options}">
          <label><input type="radio" value="${opt}" name="responses[${s.index}]"/>${opt}</label>
        </c:forEach>
      </c:if>
      <c:if test="${! q.choice}">
        <label><input name="responses[${s.index}]"/></label>
      </c:if>
    </p>
  </c:forEach>
  <p><label>응답자 직위:<br><input name="p.position"/></label></p>
  <p><label>응답자 나이:<br><input name="p.age"/></label></p>
  <p><input type="submit" value="전송"></p>
</form:form>
</body>
</html>
