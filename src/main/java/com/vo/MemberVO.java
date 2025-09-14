package com.vo;

public class MemberVO {
	String id;
	String password;
	String name;
	String register_number1;
	String register_number2;
	int	   mileage;
	
	public MemberVO() {
		
	}
	
	public MemberVO(String id, String password, String name,
			String register_number1, String register_number2, int mileage) {
		
		this.id = id;
		this.password = password;
		this.name = name;
		this.register_number1 = register_number1;
		this.register_number2 = register_number2;
		this.mileage = mileage;
	}

	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getRegister_number1() {
		return register_number1;
	}
	
	public void setRegister_number1(String register_number1) {
		this.register_number1 = register_number1;
	}
	
	public String getRegister_number2() {
		return register_number2;
	}
	
	public void setRegister_number2(String register_number2) {
		this.register_number2 = register_number2;
	}

	public int getMileage() {
		return mileage;
	}

	public void setMileage(int mileage) {
		this.mileage = mileage;
	}

	@Override
	public String toString() {
		return "MemberVO [id=" + id + ", password=" + password + ", name="
				+ name + ", register_number1=" + register_number1
				+ ", register_number2=" + register_number2 + ", mileage="
				+ mileage + "]";
	}
}