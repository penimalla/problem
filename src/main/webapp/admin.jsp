<%@ page import="java.util.*,com.example.models.Problem" %>
<%
    java.util.List<Problem> problems = (java.util.List<Problem>) request.getAttribute("problems");
%>
<!doctype html>
<html>
<head><title>Admin Panel</title></head>
<body>
  <h1>Admin — Problems</h1>
  <p><a href="<%=request.getContextPath()%>/">Home</a></p>
  <table border="1" cellpadding="6" cellspacing="0">
    <tr><th>ID</th><th>Title</th><th>Location</th><th>Status</th><th>Action</th></tr>
    <% for (Problem p : problems) { %>
      <tr>
        <td><%=p.getId()%></td>
        <td><%=p.getTitle()%></td>
        <td><%=p.getLocation()%></td>
        <td><%=p.getStatus()%></td>
        <td>
          <form method="get" action="admin" style="display:inline;">
            <input type="hidden" name="action" value="update"/>
            <input type="hidden" name="id" value="<%=p.getId()%>"/>
            <select name="status">
              <option value="Open" <%= "Open".equals(p.getStatus()) ? "selected" : "" %>>Open</option>
              <option value="In Progress" <%= "In Progress".equals(p.getStatus()) ? "selected" : "" %>>In Progress</option>
              <option value="Closed" <%= "Closed".equals(p.getStatus()) ? "selected" : "" %>>Closed</option>
            </select>
            <button type="submit">Update</button>
          </form>
        </td>
      </tr>
    <% } %>
  </table>
</body>
</html>
