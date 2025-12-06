package com.hibernate.Hibernatedemo.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Userinfo {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //Autoincrement =>id 
	private int userid;
	private String username;
	private String usercity;
	
	public Userinfo() {
		// TODO Auto-generated constructor stub
	}

	public Userinfo(int userid, String username, String usercity) {
		super();
		this.userid = userid;
		this.username = username;
		this.usercity = usercity;
	}

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUsercity() {
		return usercity;
	}

	public void setUsercity(String usercity) {
		this.usercity = usercity;
	}

	@Override
	public String toString() {
		return "Userinfo [userid=" + userid + ", username=" + username + ", usercity=" + usercity + "]";
	}
	
	
}
