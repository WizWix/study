<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Login Result (Admin)</title>
</head>
<body>
<!-- Using session -->
<!--
<p>ID: ${sessionScope.get("id")}<br>PW: ${sessionScope.get("pw")}</p>
-->
<p>ID: ${param.get("id")}<br>PW: ${param.get("pw")}</p>
</body>
</html>
