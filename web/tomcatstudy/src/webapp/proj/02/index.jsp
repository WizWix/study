<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="project.proj02.Database" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
  <link rel="stylesheet" type="text/css" href="../../_style/proj02.css"/>
  <title>게시판</title>
</head>
<body>
<% var orderedList = Database.getInstance().listArticles(); %>
<h1>게시글 목록</h1>
<table class="list">
  <tr>
    <th class="w-35px">ID</th>
    <th class="mw-150px">제목</th>
    <th class="w-100px">작성자</th>
    <th class="w-75px">작성일</th>
    <th class="w-75px">조회수</th>
    <th class="w-100px">옵션</th>
  </tr>
  <c:set var="orderedList" value="<%= orderedList %>"/>
  <c:forEach var="b" items="${orderedList}">
    <tr>
      <td>${b.id}</td>
      <td class="mw-400px">
        <c:choose>
          <c:when test="${b.repStep != 0}">
            <span class="noselect" style="padding-left:${(b.repStep - 1) * 20}px;color:grey">└&nbsp;</span><a
              href="view.jsp?id=${b.id}"><c:out value="${b.title}" escapeXml="true"/></a>
          </c:when>
          <c:otherwise>
            <a href="view.jsp?id=${b.id}"><c:out value="${b.title}" escapeXml="true"/></a>
          </c:otherwise>
        </c:choose>
      </td>
      <td><c:out value="${b.author}" escapeXml="true"/></td>
      <td><tag:date dateObj="${b.writeDate}"/></td>
      <td><fmt:formatNumber value="${b.readCnt}"/></td>
      <td>
        <button onclick="window.location.href='reply.jsp?id=${b.id}'">답글</button>
        <button onclick="doDelete(${b.id})">삭제</button>
      </td>
    </tr>
  </c:forEach>
</table>
<hr>
<button onclick="window.location.href='write.jsp'">새 글</button>
<script src="../../_script/proj02-deleteArticle.js"></script>
</body>
</html>
