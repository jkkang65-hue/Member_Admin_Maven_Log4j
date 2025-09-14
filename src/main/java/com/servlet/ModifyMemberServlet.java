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

@WebServlet("/ModifyMember")
public class ModifyMemberServlet extends HttpServlet {
       
    public ModifyMemberServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String url = null;
		HttpSession session = request.getSession();

		request.setCharacterEncoding("utf-8");
		
		MemberVO mem = (MemberVO) session.getAttribute("memberVO");
		
		System.out.println("Debug> ModifyMemberServlet.mem : " + mem);
		
		if (mem != null) {
			System.out.println("Debug> ModifyMemberServlet.mem : " + mem);
			
			MemberManageService manageService = MemberManageService.getInstance();
			
			MemberVO memberVO = new MemberVO(mem.getId(),
										request.getParameter("password"),
										request.getParameter("name"),
										request.getParameter("register_number1"),
										request.getParameter("register_number2"),
										Integer.parseInt(request.getParameter("mileage")));
			
			manageService.updateMember(memberVO);
			session.setAttribute("memberVO", memberVO);
			url = "member_detail.jsp";
		}
		else {
			request.setAttribute("login_failure_msg", "수정실패 : 로그인을 먼저 해주세요");
            url = "login_form.jsp";
		}
		
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}
}