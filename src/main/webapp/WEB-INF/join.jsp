<%--
  Created by IntelliJ IDEA.
  User: admin
  Date: 26. 2. 11.
  Time: 오후 12:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>회원가입화면</title>
</head>
<body>
<h1>회원가입화면</h1>
<c:if test="${param.result == 'error'}">
    <h1 style="color: red;">웁쓰! 회원가입 에러입니다. 다시 시도해주세요.</h1>
</c:if>
<form action="/todo/join" method="post">
    <div>
        <span>아이디: </span>
        <input type="text" name="mid" placeholder="아이디 입력" required>
    </div>
    <div style="margin-top: 10px;">
        <span>비밀번호: </span>
        <input type="password" name="mpw" placeholder="비밀번호 입력" required>
    </div>
    <div style="margin-top: 10px;">
        <span>이름: </span>
        <input type="text" name="mname" placeholder="이름 입력" required>
    </div>
    <div style="margin-top: 20px;">
        <button type="submit">회원가입</button>
        <%-- 로그인 페이지로 돌아가는 버튼 --%>
        <button type="button" onclick="location.href='/login'">로그인화면</button>
    </div>
</form>

</body>
</html>
