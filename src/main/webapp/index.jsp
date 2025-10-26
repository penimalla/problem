<%@ page import="com.example.models.User,java.util.*" %>
<%@ page session="true" %>
<%
    com.example.models.User user = (com.example.models.User) session.getAttribute("user");
%>
<!doctype html>
<html>
<head><title>Local Problem Reporter</title></head>
<body>
  <h1>Welcome to Local Problem Reporter</h1>
  <c:if test="${not empty user}">
    <!-- JSP not using JSTL to keep simple -->
  </c:if>
  <p>
    <% if (user != null) { %>
      Hello, <%= user.getName() %> | <a href="<%=request.getContextPath()%>/report">Report a problem</a>
      <% if (user.isAdmin()) { %> | <a href="<%=request.getContextPath()%>/admin?action=list">Admin Panel</a><% } %>
    <% } else { %>
      <a href="login.jsp">Login</a> | <a href="register.jsp">Register</a>
    <% } %>
  </p>
  <h2>Recent Reports</h2>
  <%
    com.example.dao.ProblemDAO pdao = new com.example.dao.ProblemDAO();
    java.util.List<com.example.models.Problem> list = pdao.findAll();
    for (com.example.models.Problem p : list) {
  %>
    <div style="border:1px solid #ccc;padding:8px;margin:8px;">
      <strong><%= p.getTitle() %></strong> — <em><%= p.getLocation() %></em><br/>
      <small>Status: <%= p.getStatus() %> | Reported at: <%= p.getCreatedAt() %></small>
      <p><%= p.getDescription() %></p>
    </div>
  <% } %>
</body>
</html>
