<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Resultado</title>
</head>
<body>

<h1>Resultado del Juego</h1>

<h2><%= request.getAttribute("mensaje") %></h2>

<br>

<a href="index.jsp">
  <button>Volver a jugar</button>
</a>

</body>
</html>