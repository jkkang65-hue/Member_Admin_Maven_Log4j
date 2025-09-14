<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Login</title>
</head>
<body>
<jsp:include page="menu.jsp"/>
    <form action="Login" method=POST>
        <table align="center">
            <tr>
                <td>id</td>
                <td><input type="text" name=id></td>
            </tr>
            <tr>
                <td>password</td>
                <td><input type="password" name=password></td>
            </tr>
            <tr>
            	<td></td>
            </tr>
            <tr>
				<td colspan=2 align="center"><input type=submit value="login"></td>
            <tr>
                <td><b> <core:if
                            test="${!empty requestScope.login_failure_message }"><font color="RED">${requestScope.login_failure_message }</font></core:if>
                </b></td>
            </tr>
        </table>
    </form>
</body>
</html>