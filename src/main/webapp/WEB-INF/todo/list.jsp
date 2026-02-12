<%--
  Created by IntelliJ IDEA.
  User: admin
  Date: 26. 2. 11.
  Time: 오전 10:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>목록화면</title>
</head>
<body>
<h1>목록화면</h1>
<br>
<div>
    <a href="/todo/register">글쓰기</a>
</div>
<br>
<ul>
    <c:forEach var="dto" items="${dtoList}">
        <li>
            <span style="width:30px;display: inline-block;">${dto.tno}</span>
            <span><a href="/todo/read?tno=${dto.tno}">${dto.title}</a></span>
            <span>${dto.dueDate}</span>
            <span>${dto.finished ? "완료" : "미완료"}</span>
        </li>
    </c:forEach>
</ul>
<form action="/logout" method="post">
    <button>로그아웃</button>
</form>
</body>
</html>