<%@ page trimDirectiveWhitespaces="true" %>
<%@ page import="helper.ext.HttpServletExtension" %>
<%@ page import="helper.ext.StringExtension" %>
<%@ page import="java.util.Map"%>
<%@ page contentType="text/plain;charset=UTF-8" pageEncoding="UTF-8" %>
<%
  if (!request.getMethod().equals("POST")) {
    out.println("If you are seeing this, something went wrong.");
    return;
  }
  String id = request.getParameter("id");
  String pw = request.getParameter("pw");
  String type = request.getParameter("type");
  if (!StringExtension.isValid(id) || !StringExtension.isValid(pw)) {
    HttpServletExtension.setErrorMessage(response, 400, "ID나 PW가 비었습니다.");
    return;
  }
  if (!StringExtension.isValid(type)) {
    HttpServletExtension.setErrorMessage(response, 400, "로그인 유형이 지정되지 않았습니다.");
    return;
  }

  Map<String, String[]> admin = Map.of(
    "admin", new String[] {"1234", "성관리"},
    "admin2", new String[] {"5678", "김관리"}
  );
  Map<String, String[]> user = Map.of(
    "abcd", new String[] {"aaaa", "전고객"},
    "efgh", new String[] {"bbbb", "이고객"}
  );

  if (type.equals("admin")) {
    var ac = admin.get(id);
    if (ac != null && pw.equals(ac[0])) {
      request.setAttribute("name", ac[1]);
      request.getRequestDispatcher("result_admin.jsp").forward(request, response);
    }
    HttpServletExtension.setErrorMessage(response, 404, "해당하는 ID가 없습니다.");
    return;
  } else if (type.equals("user")) {
    var uc = user.get(id);
    if (uc != null && pw.equals(uc[0])) {
      request.setAttribute("name", uc[1]);
      request.getRequestDispatcher("result_user.jsp").forward(request, response);
    }
    HttpServletExtension.setErrorMessage(response, 404, "해당하는 ID가 없습니다.");
    return;
  } else {
    HttpServletExtension.setErrorMessage(response, 400, "지정되지 않은 로그인 유형입니다.");
    return;
  }
%>
