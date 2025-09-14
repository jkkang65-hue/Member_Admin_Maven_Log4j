<%@page import="com.vo.MemberVO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>정보수정</title>
</head>
<body>
<jsp:include page="/menu.jsp" />

    <form action="ModifyMember" method="POST">
    	<input type="hidden" name="action" value="ModifyMember">
        <table align="center">
            <tr>
                <td><b>id</b></td>
                <td><input type=text name="id" disabled="disabled"
                    value=${sessionScope.memberVO.id }></td>
            </tr>
            <tr>
                <td><b>password</b></td>
                <td><input type=password name="password" value=${sessionScope.memberVO.password}></td>
            </tr>
            <tr>
                <td><b>이름</b></td>
                <td>
                	<input type=text name="name" value=${sessionScope.memberVO.name}>
                </td>
            </tr>
            <tr>
                <td><b>주민번호</b></td>
                <td>
                	<input type="text" name="register_number1" value=${sessionScope.memberVO.register_number1} maxlength="6" size="6">
                    - <input type=text name="register_number2" value=${sessionScope.memberVO.register_number2} maxlength="7" size="7">
				</td>
            </tr>
            <tr>
                <td><b>마일리지</b></td>
                <td>
                	<input type=text name="mileage" value=${sessionScope.memberVO.mileage}>
                </td>
            </tr>            
            <tr>
                <td><input type=submit value=정보수정></td>
                <td><input type=button
                    onclick="location.href='member_detail.jsp'"
                    value=취소>
                </td>
            </tr>
            <tr>
                <td colspan=2><core:if
                        test="${!empty requestScope.login_failure_message }">${requestScope.login_failure_message }</core:if>
 
                </td>
            </tr>
        </table>
    </form>
</body>
</html>