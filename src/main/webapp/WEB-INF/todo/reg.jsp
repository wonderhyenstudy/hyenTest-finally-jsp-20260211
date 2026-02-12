<%--
  Created by IntelliJ IDEA.
  User: admin
  Date: 26. 2. 11.
  Time: 오전 10:06
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>글쓰기화면</title>
</head>
<body>
<h1>글쓰기화면</h1>
<br>
<div>
    <a href="/todo/list">목록</a>
</div>
<br>
<form action="/todo/register" method="post">
    <div>
        <input type="text" name="title" id="" placeholder="제목을 입력해주세요">
    </div>
    <br>
    <div>
        <input type="date" name="dueDate" id="">
    </div><br><br>
    <button type="reset">초기화</button>
    <button type="submit">등록하기</button>
</form>

</body>
</html>
