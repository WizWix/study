<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="se" uri="strext" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<c:set var="id" value="${param.id}"/>
<c:set var="pw" value="${param.pw}"/>
<c:if test="${se:isValid(id) && se:isValid(pw)}">
  <p>사용자 ID: <c:out value="${id}"/><br>사용자 PW: <c:out value="${pw}"/></p>
</c:if>
