<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<a href='index.jsp'>메인페이지</a>&nbsp;&nbsp;

<c:choose>
	<c:when test="${sessionScope.memberVO == null}">
		<a href='register_form.jsp'>회원가입</a>&nbsp;&nbsp;
		<a href="login_form.jsp">로그인</a>&nbsp;&nbsp;
		<a href="search_form.jsp">검색</a>&nbsp;&nbsp;
	</c:when>
	<c:otherwise>
		<a href='Logout'>로그아웃</a>&nbsp;&nbsp;
		<a href="GetLoginMemberInfo">회원정보조회</a>&nbsp;&nbsp;
		<a href="ModifyForm">회원정보 수정</a>&nbsp;&nbsp;
		<a href="RemoveMember">회원 탈퇴</a>&nbsp;&nbsp;
<!-- 		<a href="controller?command=member_remove">회원 탈퇴</a>&nbsp;&nbsp; -->
<%--   <a href="/${initParam.context_root }/controller?command=member_remove">회원 탈퇴</a>&nbsp;&nbsp;  --%>

	</c:otherwise>
</c:choose>

<a href="GetAllMemberInfo">전체 회원정보 조회</a>
<hr width="700" align="left" noshade="noshade">