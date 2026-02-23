<%@ tag import="java.text.SimpleDateFormat" %>
<%@ tag import="java.util.Date" %>
<%@ tag body-content="empty" pageEncoding="utf-8" %>
<%= new SimpleDateFormat("yyyy년 MM월 dd일 HH:mm:ss.SSS").format(new Date()) %>
