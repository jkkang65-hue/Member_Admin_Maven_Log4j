package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.MemberManageService;
import com.vo.MemberVO;

@WebServlet("/RegisterMember")
public class RegisterMemberServlet extends HttpServlet {
       
    public RegisterMemberServlet() {

    	System.out.println("Debug> RegisterMember() is called...");
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		int result;
		String url;
		
		System.out.println("Debug> RegisterMemberServlet.doPost() is called...");
		
		
		MemberVO memberVO = (MemberVO) request.getAttribute("memberVO");
		
		System.out.println("Debug> memberVO = " + memberVO);
		
		MemberManageService manageService = MemberManageService.getInstance();
		
		result = manageService.registerMember(memberVO);
		
		System.out.println("Debug> result = " + result);
		
		if (result == 1) {
			request.setAttribute("msg", "회원 등록에 성공하였습니다.");
			url = "success.jsp";
		}
		else {
			request.setAttribute("msg", "회원 등록에 실패하였습니다.");
			url = "error.jsp";
		}
		
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);		
	}
}