package com.batch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class BatchJDBC {
	
	private static String url="jdbc:mysql://localhost:3306/myjdbc";
	private static String user="root";
	private static String pass="root";

	public static void main(String[] args) {
		boolean a=true;
		
		while(a==true) {
		Scanner sc=new Scanner(System.in);
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection(url,user,pass);
		
		if(con!=null) {
			System.out.println("connected");
		}else {
			System.out.println("Not connected");
		}
		
		System.out.println("Enter id=");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter name=");
	    String name=sc.nextLine();
	    
		
		String query="Insert into employ(id,name) values(?,?)";
		
		PreparedStatement ptmt=con.prepareStatement(query);
		ptmt.setInt(1, id);
		ptmt.setString(2, name);
		ptmt.addBatch();
		int[] row=ptmt.executeBatch();
		
		for(int i=0;i<row.length;i++) {
			
			if(row[i]==0) {
				System.out.println("Data not inserted at "+row[i]+" Index");
			}else {
				System.out.println("Data inserted successfully!!");
			}
			
			System.out.println("You want to perform operation again(y/n)");
		    String choice=sc.next();
		    
		    if(choice.toUpperCase().equals("N")) {
		    	a=false;
		    	System.out.println("Operation successfull \n Thank You!!!");
		    	break;
		    }
		}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		} 
		
		}
	}

}
