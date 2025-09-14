<%@page import="com.vo.MemberVO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>회원 등록 성공</title>
</head>
<body>
<jsp:include page="menu.jsp" />

    <table align=center border=1>
        <tr>
            <td>id</td>
            <td>${requestScope.memberVO.id}</td>
        </tr>
		<tr>
			<td>password</td>
			<td>${requestScope.memberVO.password}</td>
		</tr>
		<!--         <tr> -->
<!--             <td>password</td> -->
<%-- 			<td><%=((MemberVO) (request.getAttribute("memberVO"))) --%>
<%--                     .getPassword().substring(0, 4)%> <core:forEach begin="4" --%>
<%--                     end='<%=((MemberVO) (request.getAttribute("memberVO"))) --%>
<%--                         .getPassword().length()%>' --%>
<%--                     step="1">*</core:forEach> --%>
<!-- 			</td> -->
<!--         </tr> -->
        <tr>
            <td>이름</td>
            <td>${requestScope.memberVO.name}</td>
        </tr>
        <tr>
            <td>주민번호</td>
            <td>
            	${requestScope.memberVO.register_number1} - ${requestScope.memberVO.register_number2}
			</td>
        </tr>        
<!--         <tr> -->
<!--             <td>주민번호</td> -->
<%--             <td>${requestScope.memberVO.register_number1 } - <%=((MemberVO) (request.getAttribute("memberVO"))) --%>
<%--                     .getRegister_number2().substring(0, 3)%> --%>
<%-- 				<core:forEach begin="3" end="13" step="1">*</core:forEach> --%>
<!-- 			</td> -->
<!--         </tr> -->
        <tr>
            <td>마일리지</td>
            <td>${requestScope.memberVO.mileage }</td> 
        </tr>
        <tr>
            <td colspan=2 align="middle">
            	<input type="button" onclick="location.href = 'login_form.jsp'" value="로그인 화면으로">
			</td>
        </tr>
    </table>
</body>
</html>