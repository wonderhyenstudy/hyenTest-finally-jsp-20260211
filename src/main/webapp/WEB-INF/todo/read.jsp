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
    <title>상세보기화면</title>
</head>
<body>
<h1>상세보기화면</h1>
<br>
<a href="/todo/list">목록</a>
<br>
<a href="/todo/update?tno=${dto.tno}">수정/삭제</a>
<br>
<div>
    <input type="text" name="tno" value="${dto.tno}" id="" readonly>
</div>
<div>
    <input type="text" name="title" value="${dto.title}" id="" readonly>
</div>
<div>
    <input type="date" name="dueDate" value="${dto.dueDate}" id="">
</div>
<div>
    <input type="checkbox" name="finished" ${dto.finished ? "checked" : ""} id="" readonly>
    <span style="margin-left:10px;">${dto.finished}</span>
</div>

</body>
</html>
