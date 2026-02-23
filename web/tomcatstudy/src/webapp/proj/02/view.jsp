<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="project.proj02.Board" %>
<%@ page import="project.proj02.Database" %>
<%@ page import="helper.ext.StringExtension" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>
<%
  int id = Integer.parseInt(request.getParameter("id"));
  Board b = Database.getInstance().getArticle(id);
  pageContext.setAttribute("b", b);
  pageContext.setAttribute("content", StringExtension.escapeXml(b.getContent()).replace("\r\n", "\n").replace("\n", "<br/>"));
%>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>글 보기 - ${b.title}</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
  <link rel="stylesheet" type="text/css" href="../../_style/proj02.css"/>
</head>
<body>
<table class="view">
  <tr>
    <th>작성자</th>
    <td><c:out value="${b.author}" escapeXml="true"/></td>
    <th>글 제목</th>
    <td><c:out value="${b.title}" escapeXml="true"/></td>
  </tr>
  <tr>
    <th>작성일</th>
    <td><tag:date dateObj="${b.writeDate}" formatString="yy/MM/dd HH:mm:ss"/></td>
    <th>조회수</th>
    <td>${b.readCnt}</td>
  </tr>
  <tr>
    <th>글 내용</th>
    <td class="wrap" colspan="3"><c:out value="${content}" escapeXml="false"/></td>
  </tr>
  <tr>
    <th>옵션</th>
    <td colspan="3">
      <button onclick="window.location.href='reply.jsp?id=${b.id}'">답글</button>
      <button onclick="window.location.href='edit.jsp?id=${b.id}'">수정</button>
      <button onclick="doDelete(${b.id})">삭제</button>
    </td>
  </tr>
</table>
<p><a href="./">목록으로 돌아가기</a></p>
<script src="../../_script/proj02-deleteArticle.js"></script>
</body>
</html>
