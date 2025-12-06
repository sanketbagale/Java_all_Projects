package com.multithreading;

public class MulRunnable implements Runnable {
     @Override
	public void run() {
		
		try {
			System.out.println("Thread "+Thread.currentThread().getId()+" is running");
		}
		catch(Exception e) {
			System.out.println("Exception is catched");
		}
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=10;
		
		for(int i=0;i<n;i++) {
			
			MulRunnable m=new MulRunnable();
			Thread t=new Thread(m);	
		    t.start();	
		}

	}

}
