<html>
<body>

<h2>Login Page</h2>

<div style="color:red;">${message}</div><br/>

<form action="/login" method="post">
  <label for="username">User name:</label><br>
  <input type="text" id="username" name="username"><br><br>

  <label for="passwd">Password:</label><br>
  <input type="password" id="passwd" name="passwd"><br><br>

  <label for="dob">DoB:</label><br>
  <input type="date" id="dob" name="dob"><br><br>

  <input type="submit" value="Login">
</form>

<p>This STEM game is designed for grade 4-6 students.</p>

</body>
</html>