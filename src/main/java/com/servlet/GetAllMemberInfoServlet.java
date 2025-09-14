package com.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.service.MemberManageService;
import com.vo.MemberVO;

@WebServlet("/GetAllMemberInfo")
public class GetAllMemberInfoServlet extends HttpServlet {

    public GetAllMemberInfoServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url;
		HttpSession session = request.getSession();
		
		MemberVO memberVO = (MemberVO) session.getAttribute("memberVO");
		
		if (memberVO == null) {		// Login 안된 상태
			System.out.println("Debug> #######");
			System.out.println("Debug> memberVO = " + memberVO);
			System.out.println("Debug> GetAllMemberInfoServlet.doPost() is called...");
			
			request.setAttribute("msg", "로그인 후 전체회원정보 조회 이용바랍니다.");
			url = "error.jsp";
		}
		else {						// Login 된 상태
			MemberManageService manageService = MemberManageService.getInstance();	// memberDao
			
			ArrayList<MemberVO> list = manageService.getAllMemberList();
			
			if (list != null) {
				request.setAttribute("member_list", list);
				url = "member_list.jsp";
			}
			else
				url = "error.jsp";
		}
		
		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);
	}
}