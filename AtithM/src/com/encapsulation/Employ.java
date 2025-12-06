package com.encapsulation;

public class Employ {
  
	 private int empid;
	 private String  empname;
	
	 
	//setter 
	  public void setEmpid(int empid) {
		  this.empid=empid;
	  }
	//Getter for empid
	  public int getEmpid() {
		  return this.empid;
	  }
	  
	//setter for empname
	  public void setEmpname(String empname) {
		  this.empname=empname;
	  }
	 //getter for getname
	  public String getName() {
		  return this.empname;
	  }
	  
	public void display() {
		System.out.println("employ id is: "+empid);
		System.out.println("employ name is: "+empname);
	}
}
