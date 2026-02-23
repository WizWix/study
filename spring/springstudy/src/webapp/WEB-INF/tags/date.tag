<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ tag import="java.text.SimpleDateFormat" %>
<%@ tag import="java.util.Date" %>
<%@ tag import="helper.ext.StringExtension" %>
<%@ tag body-content="empty" pageEncoding="utf-8" %>
<%@ attribute name="dateObj" required="true" type="java.util.Date" %>
<%@ attribute name="formatString" required="false" type="java.lang.String" %>
<%
  Date date = (Date) jspContext.getAttribute("dateObj");
  String format = (String) jspContext.getAttribute("formatString");
  if (!StringExtension.isValid(format)) format = "yy/MM/dd";
  String time = new SimpleDateFormat(format).format(date);
%>
<%= time %>
