package com.multithreading;

public class MulThread implements Runnable {
  
	@Override
	public void run() {
		
		try {
			System.out.println("Thread "+Thread.currentThread().getId()+" IS running");
		}
		catch(Exception e){
			System.out.println("Exception is catched...");
		}
	}
	public static void main(String[] args) {
		
		int n=10;
		
		for(int i=0;i<n;i++) {
			MulThread m=new MulThread();
			Thread t=new Thread(m);
			t.start();
		}
	}
	
}
