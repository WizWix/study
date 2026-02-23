<%@ page import="helper.ext.StringExtension" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%
  if (!HttpServletExtension.acceptsPostOnly(request, response)) return;

  String id = request.getParameter("id");
  if (!StringExtension.isValid(id)) {
    out.println("<p>세션 ID를 입력해 주세요.</p>");
    return;
  }

  var sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
  var s = session.getAttribute("id");
  if (id.equals(s)) {
    out.print("<h2>세션 정보 확인</h2>");
    out.print("<p>");
    out.print("Attribute ID 값: " + id + "<br>");
    out.print("isNew(): " + session.isNew() + "<br>");
    out.print("세션 ID: " + session.getId() + "<br>");
    out.print("세션 생성 시간: " + sdf.format(session.getCreationTime()) + "<br>");
    out.print("세션 마지막 접속 시간: " + sdf.format(session.getLastAccessedTime()));
    out.print("</p>");
  } else {
    session.invalidate();
    session = request.getSession(true);
    session.setAttribute("id", id);
    out.print("<h2>새로운 세션이 생성되었습니다.</h2>");
    out.print("<p>");
    out.print("Attribute ID 값: " + id + "<br>");
    out.print("isNew(): " + session.isNew() + "<br>");
    out.print("세션 ID: " + session.getId() + "<br>");
    out.print("세션 생성 시간: " + sdf.format(session.getCreationTime()) + "<br>");
    out.print("세션 마지막 접속 시간: " + sdf.format(session.getLastAccessedTime()));
    out.print("</p>");
  }
%>
