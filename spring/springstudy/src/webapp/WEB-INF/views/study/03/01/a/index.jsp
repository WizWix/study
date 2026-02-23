<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>회원</title>
</head>
<body>
<label for="selector">선택: </label>
<select id="selector">
  <option value="new" selected="selected">신규</option>
  <option value="change">갱신</option>
  <option value="list">목록</option>
</select>
<hr>
<div id="new">
  <form action="<c:url value="/study/03/member1/register"/>" method="post">
    <label for="new-email">이메일: </label>
    <input type="email" id="new-email" name="email">
    <br>
    <label for="new-password1">비밀번호: </label>
    <input type="password" id="new-password1" name="password">
    <br>
    <label for="new-password2">비밀번호 다시 입력: </label>
    <input type="password" id="new-password2">
    <br>
    <label for="new-name">이름: </label>
    <input type="text" id="new-name" name="name">
    <br>
    <input type="submit">
    <input type="reset">
  </form>
</div>
<div id="change">
  <form action="<c:url value="/study/03/member1/update"/>" method="post">
    <label for="change-email">이메일: </label>
    <input type="email" id="change-email" name="email">
    <br>
    <label for="change-oldpassword">기존 비밀번호: </label>
    <input type="password" id="change-oldpassword" name="oldPassword">
    <br>
    <label for="change-password1">새 비밀번호: </label>
    <input type="password" id="change-password1" name="newPassword">
    <br>
    <label for="change-password2">새 비밀번호 다시 입력: </label>
    <input type="password" id="change-password2">
    <br>
    <input type="submit">
    <input type="reset">
  </form>
</div>
<div id="list">
  <button onclick="window.location.href='/study/03/member/list'">목록 보기</button>
</div>
<script>
  const selector = document.getElementById("selector");
  const newForm = document.getElementById("new").querySelector("form");
  const changeForm = document.getElementById("change").querySelector("form");
  const divs = [
      document.getElementById("new"),
      document.getElementById("change"),
      document.getElementById("list")
  ];

  function showSelectedDiv(selected) {
    divs.forEach(e => {e.style.display = "none";});
    const target = document.getElementById(selected);
    if (target) target.style.display = "block";
  }

  function checkPasswordEquality(passwordId, confirmPasswordId, mismatchMessage) {
    const pw = document.getElementById(passwordId).value;
    const cpw = document.getElementById(confirmPasswordId).value;
    if (pw !== cpw) {
      alert(mismatchMessage);
      return false;
    }
    return true;
  }

  showSelectedDiv(selector.value);
  selector.addEventListener("change", e => {
    const val = e.target.value;
    showSelectedDiv(val);
  });

  newForm.addEventListener("submit", e => {
    if (!checkPasswordEquality("new-password1", "new-password2", "비밀번호가 일치하지 않습니다.")) e.preventDefault();
  })
  changeForm.addEventListener("submit", e => {
    if (!checkPasswordEquality("change-password1", "change-password2", "비밀번호가 일치하지 않습니다.")) e.preventDefault();
  })
</script>
</body>
</html>
