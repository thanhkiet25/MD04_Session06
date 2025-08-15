<%--
  Created by IntelliJ IDEA.
  User: thanh
  Date: 2025/08/15
  Time: 22:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <style>
        body{
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
        }
        form{
            padding: 20px;
            width:300px;
        }
        input[type=text]{
            display: block;
            padding: 7px;
           width:  100%;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;

        }
        input[type=password]{
            display: block;
            padding: 7px;
            width:   100%;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;
        }
        button {
            width: 100%;
            padding: 10px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;
        }
        button:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>
<h1>Đăng nhập</h1>
<form action="login" method="post">
    <label for="userName">UserName</label>
    <input type="text" id="userName" name="userName"><br>
    <label for="passWord">PassWord</label>
    <input type="password" id="passWord" name="passWord"><br>
    <button type="submit">Login</button>
</form>
</body>
</html>
