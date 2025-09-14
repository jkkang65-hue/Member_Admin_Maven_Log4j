package com.service;

import java.util.ArrayList;

import com.dao.MemberDao;
import com.vo.MemberVO;

public class MemberManageService {

	static MemberManageService	manageService;
	MemberDao					memberDao;
	
	public MemberManageService() {

//		System.out.println("Debug> MemberManageService.MemberManageService() is called...");
		
		memberDao = MemberDao.getInstance();
	}
	
	public static MemberManageService getInstance() {
		
//		System.out.println("Debug> MemberManageService.getInstance() is called...");
		
		if (manageService == null) {
//			System.out.println("Debug> manageService == null");
			
			manageService = new MemberManageService();
		}
		
		return manageService;
	}
	
	public int registerMember(MemberVO memberVO) {

//		System.out.println("Debug> ################");
//		System.out.println("Debug> MemberManageService:registerMember() is called...");

		if (memberDao.selectMemberById(memberVO.getId()) != null) {
			//throw new DuplicatedIdException("ID가 중복됩니다. " + memberVO.getId());
			System.out.println("Debug> ID가 중복됩니다. " + memberVO.getId());

			return -1;
		}
		
		if (memberDao.selectMemberByRegisterNumber(
				memberVO.getRegister_number1(), memberVO.getRegister_number2()) != null) {
			System.out.println("Debug> 주민번호가 중복됩니다. "
				+ memberVO.getRegister_number1() + " - "
				+ memberVO.getRegister_number1());
			
			return -1;
		}
		
//		System.out.println("Debug> MemberManageService.registerMember() is finished...");
		
		return memberDao.insert(memberVO);				
	}
	
	public MemberVO getMemberById(String id) {

		return memberDao.selectMemberById(id);		
	}
	
	public ArrayList<MemberVO> getAllMemberList() {

		return memberDao.selectAllMember();
	}
	
	public void updateMember(MemberVO memberVO) {
		
		memberDao.update(memberVO);
	}
	
	public void removeMemberById(String id) {

		memberDao.remove(id);
	}
}