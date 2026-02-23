<%--suppress HtmlFormInputWithoutLabel --%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>새 게시글 작성</title>
  <link rel="stylesheet" type="text/css" href="../../_style/base.css"/>
  <link rel="stylesheet" type="text/css" href="../../_style/proj02.css"/>
</head>
<body>
<form action="new.do" method="post">
  <table class="view">
    <tr>
      <th>새 글 제목</th>
      <td><input name="title" type="text" maxlength="50"></td>
    </tr>
    <tr>
      <th>작성자</th>
      <td><input name="author" type="text" maxlength="10" value="홍길동"></td>
    </tr>
    <tr>
      <th>글 내용</th>
      <td><textarea name="content" rows="10" maxlength="1000"></textarea></td>
    </tr>
    <tr>
      <td colspan="2">
        <button type="submit">작성</button>
        <button type="reset">초기화</button>
      </td>
    </tr>
  </table>
</form>
</body>
</html>
