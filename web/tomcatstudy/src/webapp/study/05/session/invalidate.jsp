<%@ page import="helper.ext.HttpServletExtension"%><%@ page contentType="text/plain;charset=UTF-8" pageEncoding="UTF-8" %>
<%
  try {
    if (session != null) session.invalidate();
    HttpServletExtension.setErrorMessage(response, 200, "세션이 정상적으로 만료되었습니다.");
  } catch (Exception e) {
    HttpServletExtension.setErrorMessage(response, 500, e.getMessage());
  }
%>
