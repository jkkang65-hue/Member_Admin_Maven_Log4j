package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.service.MemberManageService;
import com.vo.MemberVO;

@WebServlet("/RemoveMember")
public class RemoveMemberServlet extends HttpServlet {
       
    public RemoveMemberServlet() {
        super();
     }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url = null;
		HttpSession session = request.getSession();
		
		MemberVO memberVO = (MemberVO) session.getAttribute("memberVO");
		
		if (memberVO == null) {		// Login 안된 상태
			System.out.println("Debug> #######");
			System.out.println("Debug> memberVO = " + memberVO);
			System.out.println("Debug> RemoveMemberServlet.doPost() is called...");
			
			request.setAttribute("msg", "로그인 후 회원 탈퇴 이용바랍니다.");
			url = "error.jsp";
		}
		else {			
			MemberManageService manageService = MemberManageService.getInstance();
			
			manageService.removeMemberById(memberVO.getId());
			url = "login_form.jsp";
			session.invalidate();		
		}
		
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);	
	}
}