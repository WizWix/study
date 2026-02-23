<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>약관 동의</title>
  <link rel="stylesheet" href="<c:url value="/_style/base.css"/>"/>
</head>
<body>
<h1>약관</h1>
<p>약관 내용 blahblahblahblah</p>
<form id="form" action="./input" method="post">
  <input type="checkbox" id="agree" name="agree"/>
  <label for="agree">약관에 동의합니다.</label>
  <input type="submit" value="다음 단계"/>
</form>
<script>
  const f = document.getElementById('form');
  f.addEventListener('submit', (e) => {
    const a = document.getElementById('agree');
    if (!a.checked) {
      e.preventDefault();
      alert('약관에 동의해야 합니다.');
    }
  })
</script>
</body>
</html>
