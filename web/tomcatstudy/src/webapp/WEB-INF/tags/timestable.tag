<%@ tag body-content="empty" pageEncoding="utf-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<table>
  <tr>
    <th colspan="9">구구단</th>
  </tr>
  <tr>
    <c:forEach var="i" begin="1" end="9">
      <th>${i}단</th>
    </c:forEach>
  </tr>
  <tr>
    <c:forEach var="i" begin="1" end="9">
      <td>
        <p>
          <c:forEach var="j" begin="1" end="9">
            ${i} x ${j} = ${i * j}<br>
          </c:forEach>
        </p>
      </td>
    </c:forEach>
  </tr>
</table>
