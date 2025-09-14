package com.dao;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.log4j.Logger;

import com.mybatis.MyBatisConnectionFactory;
import com.vo.MemberVO;

public class MemberDao implements MemberDaoImpl {

	static MemberDao memberDao;
	SqlSessionFactory sqlSessionFactory = null;
	final static Logger log = Logger.getLogger(MemberDao.class);	
	
	public MemberDao(SqlSessionFactory sqlSessionFactory) {

		this.sqlSessionFactory = sqlSessionFactory;
	}
	
	public static MemberDao getInstance() {
		
		System.out.println("Debug> MemberDao:getInstance() is called...");
		
		if (memberDao == null) {
			System.out.println("Debug> memberDao == null...");
			
			memberDao = new MemberDao(MyBatisConnectionFactory.getSqlSessionFactory());
		}
		
		System.out.println("Debug> memberDao = " + memberDao);
		
		return memberDao;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public ArrayList<MemberVO> selectAllMember() {

		ArrayList<MemberVO> list = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			list = (ArrayList)session.selectList("MemberVO.selectAllMember");
		} finally {
			session.close();
		}
		
		return list;
	}

	@Override
	public MemberVO selectMemberById(String id) {
		MemberVO memberVO = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			memberVO = session.selectOne("MemberVO.selectMemberById", id);
		} finally {
			session.close();
		}
		
		return memberVO;	
	}	

	public Object selectMemberByRegisterNumber(String register_number1,
												String register_number2) {

		MemberVO memberVO = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("register_number1", register_number1);
		params.put("register_number2", register_number2);
		
		try {
			memberVO = session.selectOne("MemberVO.selectMemberByRegisterNumber", params);
		} finally {
			session.close();
		}
		
		return memberVO;
	}	
	
	@Override
	public int insert(MemberVO member) {
		int id = -1;
		
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
            id = session.insert("MemberVO.insert", member);
        } finally {
            session.commit();
            session.close();
        }
        
        return id;
	}

	@Override
	public void update(MemberVO memberVO) {

		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
        	@SuppressWarnings("unused")
			int id = session.update("MemberVO.update", memberVO);
        } finally {
            session.commit();
            session.close();
        }		
	}

	@Override
	public void remove(String id) {
		SqlSession session = sqlSessionFactory.openSession();

		try {
			session.delete("MemberVO.delete", id);
		} finally {
			session.commit();
			session.close();
		}

		//System.out.println("debug> delete(id=" + id + ") --> deleted...");
	}
}