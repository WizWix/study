<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="se" uri="strext" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>EL Test</title>
</head>
<body>
<c:choose>
  <c:when test="${se:isValid(param.get('id'))}">
    <c:set var="id" value="${param.get('id')}"/>
  </c:when>
  <c:otherwise>
    <c:set var="id" value="hong"/>
  </c:otherwise>
</c:choose>
<c:choose>
  <c:when test="${se:isValid(param.get('pw'))}">
    <c:set var="pw" value="${param.get('pw')}"/>
  </c:when>
  <c:otherwise>
    <c:set var="pw" value="1234"/>
  </c:otherwise>
</c:choose>
<form id="loginForm" action="result.jsp" method="post">
  <label for="id">ID: </label><input type="text" id="id" name="id" value="${id}"><br>
  <label for="pw">PW: </label><input type="password" id="pw" name="pw" value="${pw}"><br>
  <br>
  <input type="submit" value="로그인">
  <input type="reset" value="다시 작성">
</form>
<div id="result" style="display: none"></div>
<hr>
<h4>학과 배열 출력</h4>
<%
  String[] arr = new String[]{"컴공", "정통", "경영", "행정"};
  pageContext.setAttribute("array", arr);
%>
<p>
  <c:forEach items="${array}" var="cur" varStatus="loop">
    ${loop.index}번째: ${cur} (${loop.current})<br>
  </c:forEach>
</p>
<h4>과목 ArrayList 출력</h4>
<%
  ArrayList<String> arr2 = new ArrayList<>(List.of("SQL응용", "JSP/Servlet", "ERP정보시스템"));
  pageContext.setAttribute("arr2", arr2);
%>
<p>
  <c:forEach items="${arr2}" var="item" varStatus="loop">
    <c:choose>
      <c:when test="${loop.index == 0}">
        1st: ${item}<br>
      </c:when>
      <c:when test="${loop.index == 1}">
        2nd: ${item}<br>
      </c:when>
      <c:when test="${loop.index == 2}">
        3rd: ${item}<br>
      </c:when>
      <c:otherwise>
        ${loop.index + 1}th: ${item}<br>
      </c:otherwise>
    </c:choose>
  </c:forEach>
</p>
<h4>교수 Map 출력</h4>
<%
  Map<String, String> map = Map.of("학과", "컴퓨터공학과", "성명", "강준상", "직위", "교수", "전화", "010-123-4567");
  pageContext.setAttribute("map", map);
%>
<p>
  <c:forEach items="${map}" var="item">
    ${item.key}: ${item.value}<br>
  </c:forEach>
</p>
</body>
<script src="../../_script/handleFormSubmit.js"></script>
<script>
  function onSuccess(str) {
    const result = document.getElementById('result')
    result.innerHTML = str
    result.style.display = 'block'
  }

  function onError(msg) {
    const result = document.getElementById('result')
    result.innerHTML = msg
    result.style.display = 'block'
  }

  document.getElementById('loginForm').addEventListener('submit', e => handleFormSubmit(e, str => onSuccess(str), err => onError(err.message)))
</script>
</html>
