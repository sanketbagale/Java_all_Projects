package com.javastrings;

public class Stringmethods {

	public static void main(String[] args) {
		
		
		
//		int length=str.length();//5
//		System.out.println("Length of str is:"+str.length());
//		System.out.println(length);
//		
//		System.out.println(str.charAt(0));
//		System.out.println(str.charAt(1));
//		System.out.println(str.charAt(2));
//		
//		String str="Hello";
//		String rev="";
//		
//		for(int i=str.length()-1;i>=0;i--) {
//			rev=rev+str.charAt(i);
//		}
//       
//		System.out.println("REv string is="+rev);
		
//		String str="Hello";
		
		
		//isEmpty()
//		boolean val=str.isEmpty();
//		System.out.println(str.isEmpty());
//		
		
		//toUpperCase()

//		System.out.println(str.toUpperCase());
//		
		
		//toLowerCase()
//		System.out.println(str.toLowerCase());
		
//		String str="  Hello";
//		System.out.println("str="+str.indexOf('H'));
//		System.out.println(str.trim());
//		String str2=str.trim();//Hello
//		System.out.println("str2 is="+str2);
//		System.out.println("str2="+str2.indexOf('H'));
//		String name="  My name is sanket  ";
//        System.out.println(name.trim()); 	
//        System.out.println();
//        
//        //replace()
//        System.out.println(str.trim().replace('H', 'F'));
//        
//        System.out.println(name.replace("sanket","Omkar"));
//        
//        //contains()
//        System.out.println(name.contains("is"));
//        
//        System.out.println(name.contains("as"));
//        
//        System.out.println(name.trim().startsWith("M"));
//        
//        System.out.println(name.trim().endsWith("t"));
//        
        //lastIndexOf
//        String ch="banana";
//        System.out.println(ch.indexOf('n'));
//        System.out.println(ch.lastIndexOf('n'));
//        
//          
//		//equals()
//          String str1="hello";
//          String str3="Hello";
//          String str2=new String("hello");
//          
//          System.out.println(str1==str2);
//          System.out.println(str1.equals(str2));
//          System.out.println(str1.equals(str3));
//          System.out.println(str1.equalsIgnoreCase(str3));
		
//		int i = 1;
//		do{ i += 2; }while(i < 5);
//		System.out.println(i);
		   
//		for(int i = 5; i > 0; i--){ 
//			if(i == 3) 
//				break; 
//			System.out.print(i); 
//			}
        
//		String[] arr = new String[5];
//		System.out.println(arr[0]);
		
//		for(int i=1; i<=3; i++){
//		  for(int j=1; j<=i; j++){
//		    System.out.print(""*"");
//		  }
//		}
		
//		int[] x = new int[3];
//		x[0]=1;
//		x[1]=2;
//		x[2]=3;
//		
//		
//		int[] y = x;//{1,2,3}
//		y[1] = 10;
//		//System.out.println(x[1]);
//        
//		for(int i=0;i<x.length;i++) {
//        	System.out.println(x[i]);
//        }
//		
//        for(int i=0;i<y.length;i++) {
//        	System.out.println(y[i]);
//        }
         
		String n1="Hello";
		String n2="Hemlo";
//		System.out.println(n1.compareTo(n2));  // 72-102=-30
		
	//	System.out.println(n1.compareToIgnoreCase(n2));
		
//		System.out.println(n1.substring(3));
//		System.out.println(n1.substring(0, 5));  //end-1
//		
//		char[] ch=n1.toCharArray();
//		for(int i=0;i<ch.length;i++) {
//			System.out.println(ch[i]);
//		}
//		
//		
//		int i=10;
//		String n=String.valueOf(i);
//		System.out.println(n);
		
		String name="My name is sanket";
		
		String[] ch=name.split(" ");
		
		for(int i=0;i<ch.length;i++) {
			System.out.println(ch[i]);
		}
		System.out.println(ch[1]);
		
		String name1="asdfas";
		System.out.println(name.concat(name1));
		
	}

}
