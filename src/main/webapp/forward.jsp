<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ page isELIgnored ="false" %>
  
<%@ page import="com.vo.MemberVO" %>
<% request.setCharacterEncoding("utf-8");%>

<%-- "${context_root}" = ${context_root} --%>

<jsp:useBean id="memberVO" scope="request" class="com.vo.MemberVO" />
<jsp:setProperty property="*" name="memberVO" />
<jsp:forward page="${param.action}" />


<%-- <jsp:forward page="${context_root}/${param.action}" /> --%>