<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>전체 회원정보 조회결과</title>
</head>
<body>
<jsp:include page="/menu.jsp"/>

<br>
<br>
    <table align="center" border="1" cellspacing="0" width=640>
        <tr>
            <td align="center"><b>순번</b></td>
            <td align="center"><b>ID</b></td>
            <td align="center"><b>이름</b></td>
            <td align="center"><b>Password</b></td>
            <td align="center"><b>주민번호</b></td>
            <td align="center"><b>마일리지</b></td>
        </tr>
        <core:forEach items="${requestScope.member_list }" var="list" varStatus="index">
            <tr>
                <td align="center">${index.count }</td>
                <td align="center">${list.id }</td>
                <td align="center">${list.name }</td>
                <td align="center">${list.password }</td>
                <td align="center">${list.register_number1 } - ${list.register_number2 }</td>
                <td align="center">${list.mileage }</td>
            </tr>
        </core:forEach>
    </table>
</body>
</html>