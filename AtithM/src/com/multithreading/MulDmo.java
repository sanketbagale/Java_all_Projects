package com.multithreading;

public class MulDmo extends Thread{
	
	@Override
	public void run() {
		
		try {
			
			
			System.out.println("Thread " +Thread.currentThread().getId());
			Thread.sleep(1000);
			
		}
		catch(Exception e){
			System.out.println("Exception is catched");
		}
		
	}
	

	public static void main(String[] args) {
		
		int n=11; //number of thread to run
		
	   for(int i=0;i<n;i++) {	
       MulDmo m=new MulDmo();
       m.start();
      
	   }
       
		
	}

}
