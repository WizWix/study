<%@ page import="java.util.Date" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="tag" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
  <title>JSTL tag</title>
</head>
<body>
<p>현재 시각은 <tag:now/>입니다.</p>
<hr>
<c:set var="now" value="<%= new Date() %>"/>
<p>
  현재 시각은
  <tag:out>
    ${now}
  </tag:out>
</p>
<hr>
<tag:timestable/>
<hr>
</body>
</html>
