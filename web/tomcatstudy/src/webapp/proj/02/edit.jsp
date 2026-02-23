<%--suppress HtmlFormInputWithoutLabel --%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="project.proj02.Database" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>게시글 수정</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
  <link rel="stylesheet" type="text/css" href="../../_style/proj02.css"/>
</head>
<body>
<c:set var="id" value="${param.id}"/>
<c:set var="b" value='<%= Database.getInstance().getArticle(Integer.parseInt(request.getParameter("id"))) %>'/>
<form action="update.do" method="post">
  <input name="id" type="hidden" value="${id}"/>
  <table class="view">
    <tr>
      <th>글 제목</th>
      <td><input name="title" type="text" maxlength="50" value="${b.title}"></td>
    </tr>
    <tr>
      <th>작성자</th>
      <td><input type="text" maxlength="10" value="${b.author}" readonly="readonly"></td>
    </tr>
    <tr>
      <th>글 내용</th>
      <td><textarea name="content" rows="10" maxlength="1000">${b.content}</textarea></td>
    </tr>
    <tr>
      <td colspan="2">
        <button type="submit">갱신</button>
        <button type="reset">초기화</button>
      </td>
    </tr>
  </table>
</form>
</body>
</html>
