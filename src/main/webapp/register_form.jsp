<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>회원가입</title>
</head>
<body>

    <jsp:include page="menu.jsp" />    
<%--     <form action="/${initParam.context_root}/forward.jsp" method="POST"> --%>
	<form action="forward.jsp" method="POST">
        <input type="hidden" name="action" value="RegisterMember">
        <table align="Center">
            <tr>
                <td><b>id</b></td>
                <td><input type="text" name="id"></td>
            </tr>
            <tr>
                <td><b>password</b></td>
                <td><input type="password" name="password"></td>
            </tr> 
            <tr>
                <td><b>이름</b></td>
                <td><input type="text" name="name"></td>
            </tr> 
            <tr>
                <td><b>주민번호</b></td>
                <td>
                	<input type="text" name="register_number1" maxlength="6" size="6"> - 
                	<input type="password" name="register_number2" maxlength="7" size="7">
				</td>
            </tr>
            <tr>
                <td colspan=2 rowspan="4"></td>
            </tr>
            <tr></tr>
            <tr></tr>
            <tr></tr>
            <tr>
                <td colspan=2 align="center">
                	<input type="submit" value="가  입">
                	<input type="reset" value="초기화">
                </td>
            </tr>
        </table>
    </form>
</body>
</html>