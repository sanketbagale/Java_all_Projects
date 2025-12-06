package com.copyconstructor;

public class Copyconstructor {
   
	private int empid;
	private String empname;
	private int salary;
	
	public Copyconstructor() {
		// TODO Auto-generated constructor stub
	}

	public Copyconstructor(int empid, String empname, int salary) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.salary = salary;
	}
    
	public Copyconstructor(Copyconstructor c) {
		this.empid=c.empid;
		this.empname=c.empname;
		this.salary=c.salary;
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

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public void display() {
		System.out.println("EmpID="+empid+" Empname="+empname+" Salary="+salary);
	}
	
	
	
}
