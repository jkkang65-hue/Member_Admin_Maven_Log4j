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

@WebServlet("/Login")
public class LoginServlet extends HttpServlet {
       
    public LoginServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url;
		String id = request.getParameter("id");
		String password = request.getParameter("password");
		
		System.out.println("Debug> id = " + id + ", password = " + password);
		 
		
		MemberManageService manageService = MemberManageService.getInstance();	// memberDao
		
		HttpSession session = request.getSession();
		MemberVO memberVO = manageService.getMemberById(id);
		
		if (memberVO != null) {
			if (memberVO.getPassword().equals(password)) {
				session.setAttribute("memberVO", memberVO);
				url = "login_success.jsp";
			}
			else {
				request.setAttribute("login_failure_msg", "password가 일치하지 않습니다.");
				url = "login_form.jsp";
			}
		}
		else {
			url = "login_form.jsp";
			request.setAttribute("login_failure_msg", "ID를 확인해주세요.");
		}
		
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}
}