<%@page import="com.vo.MemberVO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>My Page</title>
</head>
<body>
<jsp:include page="menu.jsp"/>

    <table align="center" border="1" cellspacing="0" width="300"
        height="150">
        <tr>
            <td colspan=2 align="center"><b>회원 정보</b></td>
        </tr>
        <tr>
            <td align="center">id</td>
            <td>${sessionScope.memberVO.id}</td>
        </tr>
        <tr>
            <td align="center">password</td>
            <td>${sessionScope.memberVO.password}</td>
        </tr>        
        <tr>
            <td align="center">이름</td>
            <td>${sessionScope.memberVO.name}</td>
        </tr>
            <tr>
                <td align="center">주민번호</td>
                <td>
                	<input type="text" name="register_number1" value=${sessionScope.memberVO.register_number1} maxlength="6" size="6"> - 
                	<input type="password" name="register_number2" value=${sessionScope.memberVO.register_number2} maxlength="7" size="7">
				</td>
            </tr>       
        <tr>
            <td align="center">마일리지</td>
            <td>${sessionScope.memberVO.mileage}</td>
        </tr>
        <tr>
            <td colspan=2 align="center">
            	<input type="button" onclick="location.href = 'ModifyForm'" value="정보수정">
            	<input type="button" onclick="location.href = 'login_success.jsp'" value="나가기">
            	<input type="button" onclick="location.href = 'RemoveMember'" value="회원탈퇴">
			</td>
        </tr>
    </table>
</body>
</html>