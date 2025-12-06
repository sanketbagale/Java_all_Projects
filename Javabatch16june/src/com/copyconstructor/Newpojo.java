package com.copyconstructor;

public class Newpojo {
  private int pnr;
  private String name;
  private String depart;
  
  public Newpojo() {
	// TODO Auto-generated constructor stub
  }

  public Newpojo(int pnr, String name, String depart) {
	super();
	this.pnr = pnr;
	this.name = name;
	this.depart = depart;
  }

  public int getPnr() {
	return pnr;
  }

  public void setPnr(int pnr) {
	this.pnr = pnr;
  }

  public String getName() {
	return name;
  }

  public void setName(String name) {
	this.name = name;
  }

  public String getDepart() {
	return depart;
  }

  public void setDepart(String depart) {
	this.depart = depart;
  }

  @Override
  public String toString() {
	return "Newpojo [pnr=" + pnr + ", name=" + name + ", depart=" + depart + "]";
  }
  
  
}
