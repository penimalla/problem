<!doctype html>
<html>
<head><title>Report a Problem</title></head>
<body>
  <h1>Report a Problem</h1>
  <form method="post" action="report">
    Title:<br/><input type="text" name="title" required/><br/>
    Description:<br/><textarea name="description" rows="6" cols="40" required></textarea><br/>
    Location:<br/><input type="text" name="location" required/><br/>
    <!-- Image upload not implemented in this simple starter -->
    <button type="submit">Submit</button>
  </form>
  <p><a href="<%=request.getContextPath()%>/">Home</a></p>
</body>
</html>
