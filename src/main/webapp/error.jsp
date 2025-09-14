<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>error.jsp</title>
</head>

<body>
<jsp:include page="menu.jsp"/>
	<c:if test="${requestScope.msg != null }">
	실행 도중 오류가 발생했습니다.<br>
	<br>
	<b><오류 내용></b><br>
	${msg}
	</c:if>
<a href='index.jsp'>메인페이지로 이동</a>

</body>
</html>