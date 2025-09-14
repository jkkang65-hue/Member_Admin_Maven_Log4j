package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.vo.MemberVO;

@WebServlet("/GetLoginMemberInfo")
public class GetLoginMemberInfoServlet extends HttpServlet {
       
     public GetLoginMemberInfoServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url;
		HttpSession session = request.getSession();
		
		//MemberManageService manageService = MemberManageService.getInstance();	// memberDao
		
		MemberVO memberVO = (MemberVO) session.getAttribute("memberVO");
		
		System.out.println("Debug> GetLoginMemberInfoServlet.memberVO = " + memberVO);
		
		if (memberVO != null) {
			url = "member_detail.jsp";
		}
		else {
			request.setAttribute("msg", "로그인 후 이용바랍니다.");
			url = "error.jsp";
		}
		
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}
}