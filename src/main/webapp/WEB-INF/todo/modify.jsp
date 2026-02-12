<%--
  Created by IntelliJ IDEA.
  User: admin
  Date: 26. 2. 11.
  Time: 오전 10:06
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>수정화면</title>
</head>
<body>
<h1>수정화면</h1>
<br>
<div>
    <a href="/todo/list">목록</a>
</div>
<br>
<form id="form1" action="/todo/update" method="post">
    <div>
        <input type="text" name="tno" value="${dto.tno}" readonly>
    </div>
    <div>
        <input type="text" name="title" value="${dto.title}" >
    </div>
    <div>
        <input type="date" name="dueDate" value="${dto.dueDate}">
    </div>
    <div>
        <input type="checkbox" name="finished" ${dto.finished ? "checked" : ""}>
    </div>
    <br>
    <div>
        <button type="submit">수정</button>
    </div>
</form>
<form id="form2" action="/todo/delete" method="post">
    <input type="hidden" name="tno" value="${dto.tno}" readonly>
    <div>
        <button type="submit">삭제</button>
    </div>
</form>


</body>
</html>
