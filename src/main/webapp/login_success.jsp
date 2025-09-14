<%@page import="com.vo.MemberVO"%>
<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>로그인 성공</title>
</head>
<body>

<jsp:include page="menu.jsp"/>

<center>${sessionScope.memberVO.id} 님 환영합니다.</center><br><br>

    <table align="center">
        <tr>
            <td>이름 : </td>
            <td>${sessionScope.memberVO.name}</td> 
        </tr>
        <tr>
        	<td>Password : </td>
            <td>${sessionScope.memberVO.password}</td> 
        </tr>
			<td>주민번호 : </td>
            <td>${sessionScope.memberVO.register_number1} - ${sessionScope.memberVO.register_number2}</td>
        <tr>            
        </tr>
        <tr>
            <td>마일리지 : </td>
            <td>${sessionScope.memberVO.mileage}</td> 
        </tr>
        <tr>
            <td colspan=2></td>
        </tr>
        <tr>
            <td colspan=2></td>
        </tr>
        <tr>
            <td colspan=2>
            	<input type="button" onclick="location.href = 'Logout'" value="로그아웃">
			</td>
        </tr>
        <tr>
            <td colspan=2>
            	<input type="button" onclick="location.href = 'GetLoginMemberInfo'"
            		value="회원정보조회(로그인한 회원의 정보)">
			</td>
        </tr>
 
    </table>
 
</body>
</html>