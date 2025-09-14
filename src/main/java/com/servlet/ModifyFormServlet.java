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

@WebServlet("/ModifyForm")
public class ModifyFormServlet extends HttpServlet {
       
    public ModifyFormServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url = null;
		HttpSession session = request.getSession();
		
		MemberVO mem = (MemberVO) session.getAttribute("memberVO");
		
		System.out.println("Debug> ModifyFormServlet.mem : " + mem);
		
		if (mem != null) {
			url = "modify_form.jsp";
		}
		else {
			request.setAttribute("msg", "로그인 후 이용바랍니다.");
            url = "login_form.jsp";
		}
		
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}
}