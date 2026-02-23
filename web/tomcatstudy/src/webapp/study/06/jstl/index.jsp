<%@ page import="study.study06.Member" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%-- List of JSTL tags
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="x" uri="jakarta.tags.xml" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="sql" uri="jakarta.tags.sql" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" type="text/css" href="../../../_style/base.css"/>
  <title>JSTL</title>
</head>
<body>
<h4>JSTL c:set, c:out 테스트</h4>
<c:set var="uri" value="${pageContext.request.requestURI}"/>
<p>URI: ${pageScope.uri}</p>
<!-- -->
<hr>
<% Member m = new Member("ABC", 30); %>
<c:set target="<%= m %>" property="name" value="홍길동"/>
<p>
  Member.name = <%= m.getName() %> (= 홍길동)<br>
  <c:set var="m" value="<%= m %>"/>
  <c:set target="${m}" property="name" value="장길산"/>
  Member.name = ${m.name} (= 장길산)<br>
  <c:set var="mage">${m.age}</c:set>
  Member.age = ${mage} (= 30)<br>
  Member.age = <c:out value="${mage}"/> (= 30)
</p>
<h4>JSTL c:forEach 테스트</h4>
<c:set var="mm" value='<%= new HashMap<String, String>() %>'/> <!-- Use '' for delaring Java object for using "" inside of the code -->
<c:set target="${mm}" property="TEL1" value="01012345678"/>
<c:set target="${mm}" property="TEL2" value="01011112222"/>
<p>
  <c:forEach items="${mm}" var="item" varStatus="loop">
    ${item.key}: ${item.value}<br>
  </c:forEach>
</p>
<!-- -->
<hr>
<c:set var="lunch" value='<%= new String[] {"백반", "돈가스", "라멘", "제육볶음"} %>'/>
<c:set var="lunchStr" value=""/>
<c:forEach items="${lunch}" var="item" varStatus="loop">
  <c:set var="lunchStr" value="${lunchStr.concat(item)}"/>
  <c:if test="${!loop.last}">
    <c:set var="lunchStr" value="${lunchStr.concat(',')}"/>
  </c:if>
</c:forEach>
<c:set var="name" value="hong"/>
<p>
  <c:forEach items="${lunch}" varStatus="loop">
    ${loop.index + 1}번째 메뉴: ${loop.current}<br>
  </c:forEach>
</p>
<button id="lunchSelect">점심 메뉴 선택</button>
<div id="lunchResult"></div>
<script>
  const name = '<c:out value="${name}"/>';
  const option = '<c:out value="${lunchStr}"/>';
  document.getElementById('lunchSelect').addEventListener('click', function () {
    const data = new URLSearchParams();
    data.append('name', name);
    data.append('option', option);
    console.log(data);
    fetch('lunch.jsp', {
      method: 'POST',
      body: data
    }).then(async res => {
      if (!res.ok) throw new Error(await res.text());
      return res.text();
    }).then(content => document.getElementById('lunchResult').innerHTML = content)
      .catch(err => document.getElementById('lunchResult').innerHTML = err.message);
  });
</script>
<!-- -->
<hr>
<c:set var="v1" value="0"/>
<c:forEach var="c" begin="1" end="100" step="1">
  <c:if test="${c % 2 == 1}">
    <c:set var="v1" value="${v1 + c}"/>
  </c:if>
</c:forEach>
<p>1부터 100까지의 홀수 합: ${v1}</p>
<!-- -->
<hr>
<p>구구단 4단</p>
<ul>
  <c:forEach var="i" begin="1" end="9">
    <li>4 * ${i} = ${i * 4}</li>
  </c:forEach>
</ul>
<!-- -->
<hr>
<c:set var="intArr" value="<%= new Integer[] {1, 2, 3, 4, 5} %>"/>
<p>
  <c:forEach items="${intArr}" var="i" begin="2" end="4" varStatus="loop">
    ${loop.index}-${loop.count}-[${i}]<br>
  </c:forEach>
</p>
<!-- -->
<hr>
<c:set var="map" value='<%= Map.of("name", "HongKilDong", "today", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date())) %>'/>
<p>
  <c:forEach items="${map}" var="i">
    ${i.key} = ${i.value}<br>
  </c:forEach>
</p>
<h4>JSTL c:if 테스트</h4>
<p>
  <a href="?">빈 Parameter</a><br>
  <a href="?q=aaa">q=aaa</a><br>
  <a href="?q=aaa&age=200">q=aaa&age=200</a>
</p>
<p>
  <c:if test="true">
    이 문장은 반드시 출력됨.<br>
  </c:if>
  <c:if test="${param.q != null}">
    q 값이 지정되어 있으며 그 값은 ${param.q}임.<br>
  </c:if>
  <c:if test="${param.age != null and param.age > 20}">
    나이가 20세 이상.<br>
  </c:if>
</p>
<h4>JSTL 지연 표현 테스트</h4>
<% pageContext.setAttribute("map", new HashMap<String, String>()); %>
<c:set target="${map}" property="color" value="빨강"/>
<p>
  좋아하는 색: ${map.color}<br> <!-- 빨강 -->
  <c:set var="favColor" value="#{map.color}"/> <!-- favColor will be 파랑 because of next line -->
  <c:set target="${map}" property="color" value="파랑"/>
  #좋아하는 색: ${favColor}<br> <!-- 파랑 -->
  <c:set var="favColor" value="${map.color}"/> <!-- 반드시 필요한 건 아님 -->
  $좋아하는 색: ${favColor}<br> <!-- 파랑 -->
</p>
<h4>JSTL c:forTokens 테스트</h4>
<ul>
  <c:forTokens var="i" items="빨강색,주황색,노랑색,초록색,파랑색,남색,보라색" delims=",">
    <li>${i}</li>
  </c:forTokens>
</ul>
</body>
</html>
