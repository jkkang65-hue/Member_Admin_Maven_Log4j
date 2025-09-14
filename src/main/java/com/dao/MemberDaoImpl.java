package com.dao;

import java.util.ArrayList;

import com.vo.MemberVO;

public interface MemberDaoImpl {

	ArrayList<MemberVO>		selectAllMember();
	MemberVO				selectMemberById(String id);
	
	int insert(MemberVO member);
	void update(MemberVO memberVO);
	void remove(String id);
}