package com.encapsulation;

public class Employ {
   
	private int empid;
	private  String empname;
	
	
	//Setter for empid
	
	public void setEmpid(int empid) {
		this.empid=empid;
	}
	
	//Getter for empid
	public int getEmpid(){
		return this.empid;
	}
	
	public void setEmpname(String empname) {
		this.empname=empname;
	}
	
	public String getEmpname() {
		return this.empname;
	}
	
	
	public void display() {
		
		System.out.println("emp id is:"+ empid);
		System.out.println("emp name is :"+ empname);
	}
}
