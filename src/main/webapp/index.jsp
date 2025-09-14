<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>    
<%@ page isELIgnored ="false" %>    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>

<body>

<jsp:include page="menu.jsp"/>

<%-- "${sessionScope.memberVO}"" = ${sessionScope.memberVO} --%>

Session time out = <%=session.getMaxInactiveInterval() %>
<br>
<br>

<h1>회원관리</h1>
<c:choose>
	<c:when test="${sessionScope.memberVO == null}">
		<a href='register_form.jsp'>회원가입</a><br>
		<a href="login_form.jsp">로그인</a><br>
		<a href="search_form.jsp">검색</a><br>
	</c:when>
	<c:otherwise>
		<a href='Logout'>로그아웃</a><br>
		<a href="GetLoginMemberInfo">회원정보조회</a><br>
		<a href="ModifyForm">회원정보 수정</a><br>
		<a href="RemoveMember">회원 탈퇴</a><br>
<!-- 		<a href="controller?command=member_remove">회원 탈퇴</a>&nbsp;&nbsp; -->
<%--   <a href="/${initParam.context_root }/controller?command=member_remove">회원 탈퇴</a>&nbsp;&nbsp;  --%>

	</c:otherwise>
</c:choose>
<!-- <a href='controller?command=member_list'>전체 회원 조회</a> -->

</body>
</html>