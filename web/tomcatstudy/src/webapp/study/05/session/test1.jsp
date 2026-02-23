<%@ page import="java.text.SimpleDateFormat" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Session Data Test</title>
</head>
<body>
<% var sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS"); %>
<p>세션 ID: <%= session.getId() %><br>세션 생성 시간: <%= sdf.format(session.getCreationTime()) %><br>최근 접근
  시간: <%= sdf.format(session.getLastAccessedTime()) %>
</p>
<p>ID: <%= session.getAttribute("memberId") %><br>이름: <%= session.getAttribute("memberName") %>
</p>
<hr>
<p>
  <button onclick="invalidateSession()">세션 무효화</button>
</p>
<script>
  function invalidateSession() {
    fetch('invalidate.jsp', {method: 'POST'}).then(res => {
      if (res.ok) {
        return res.text()
      } else {
        return res.text().then(errorText => {
          throw new Error(errorText)
        })
      }
    }).then(resText => {
      alert(resText.trim())
    }).catch(err => alert(err))
  }
</script>
</body>
</html>
