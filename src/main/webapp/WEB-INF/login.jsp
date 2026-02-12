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
    <title>로그인화면</title>
</head>
<body>
<h1>로그인화면</h1>
<c:if test="${param.result == 'error'}">
    <h1>웁쓰! 로그인 에러입니다.</h1>
</c:if>
<form action="/login" method="post">
    <div>
        <input type="text" name="mid">
        <input type="text" name="mpw">
        <input type="checkbox" name="auto" style="margin-left:6px; margin-right:6px;"><span>자동로그인</span>
    </div>
    <div>
        <button type="submit">로그인</button>
    </div>
</form>
<div>
    <a href="/join">회원가입</a>
</div>

</body>
</html>
