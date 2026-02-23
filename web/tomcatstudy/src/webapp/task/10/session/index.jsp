<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Session Test</title>
</head>
<body>
<form id="idForm" action="session.jsp" method="post">
  <label for="id">ID: </label><input type="text" id="id" name="id" value="hong">
  <input type="submit" value="확인">
</form>
<div id="result"></div>
<script src="../../../_script/handleFormSubmit.js"></script>
<script>
  function setContent(str) {
    document.getElementById('result').innerHTML = str
  }
  document.getElementById("idForm").addEventListener('submit', e => {
    handleFormSubmit(e, c => setContent(c), e => setContent(e.message))
  })
</script>
</body>
</html>
