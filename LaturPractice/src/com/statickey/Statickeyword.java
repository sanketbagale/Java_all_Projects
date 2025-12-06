package com.statickey;

public class Statickeyword {
 
	private int empid;
	private String empname;
	
	private static String Companyname="Logipool";
   
	public Statickeyword() {
		
	}
	
	
	 
	public Statickeyword(int empid, String empname) {
	
		this.empid = empid;
		this.empname = empname;
	}
 
	 
	


	public int getEmpid() {
		return empid;
	}



	public void setEmpid(int empid) {
		this.empid = empid;
	}



	public String getEmpname() {
		return empname;
	}
    


	public void setEmpname(String empname) {
		this.empname = empname;
	}



	



	public void display() {
		System.out.println("name: "+  empname +"empid: "+ empid+ "companyname: " +Companyname    );
	}
	
	public static void main(String[] args) {
		
		
	Statickeyword st=new Statickeyword(101,"sanket");
	Statickeyword st1=new Statickeyword(102,"sanket");
	Statickeyword st2=new Statickeyword(103,"sanket");
	Statickeyword st3=new Statickeyword(104,"sanket");
	st.display();
	st1.display();
	st2.display();
	st3.display();
	
	System.out.println("Inside main method");
		
	}

}
