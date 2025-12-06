package com.loops;
import java.util.Scanner;
public class square {

	public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.println("Enter a number for Square");
    int num=s.nextInt();
    //int sq=0;
     for(int i=1;i<=num;i++) {
    	 System.out.println( i +"="+(i*i));
     }
     
	}

}
