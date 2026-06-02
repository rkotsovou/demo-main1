<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Καθηγητής - Login</title>
    <style>
          body {
              margin: 0;
              font-family: Arial, sans-serif;
              background: #f4f6f9;
              display: flex;
              justify-content: center;
              align-items: center;
              height: 100vh;
          }
          .login-card {
              background: white;
              padding: 30px 40px;
              width: 360px;
              border-radius: 10px;
              box-shadow: 0 8px 20px rgba(0,0,0,0.1);

          }
          .login-card h2 {
              text-align: center;
              margin-bottom: 20px;

          }
          .error {
              color: red;
              text-align: center;
              margin-bottom: 15px;
          }
          input[type="text"],
          input[type="password"] {
              width: 100%;
              padding: 10px;
              margin: 8px 0 15px 0;
              border: 1px solid #ccc;
          }
          input[type="submit"] {
              width: 100%;
              padding: 10px;
              font-size: 16px;
              cursor: pointer;
          }

          label {
              font-size: 14px;
              color: #444;
          }
    </style>
</head>
  <body>
          <div class="login-card">

          <h2>Σύνδεση Καθηγητή</h2>

          <% String errorMessage = (String) request.getAttribute("errorMessage"); %>
          <% if (errorMessage != null) { %>
          <div class="error"><%= errorMessage %></div>
          <% } %>

          <form action="professor?action=login" method="POST">

          <label>Username</label>
          <input type="text" name="username" required>

          <label>Password</label>
          <input type="password" name="password" required>

          <label>Τμήμα</label>
          <input type="text" name="department" required>

          <input type="submit" value="Είσοδος">

          </form>
  </body>
</html>
