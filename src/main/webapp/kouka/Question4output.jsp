<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Question4</title>
</head>
<body>

<h1>Question4</h1>

<p>入力されたお名前は・・・</p>
<p><%= request.getAttribute("username") %></p>
<p>ですね！</p>

</body>
</html>