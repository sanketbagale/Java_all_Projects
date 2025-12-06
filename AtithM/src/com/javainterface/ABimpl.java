package com.javainterface;

public class ABimpl  implements Ainterface,Binterface{

	@Override
	public void displayB() {
		System.out.println("Method from B inteface");
		
	}

	@Override
	public void displayA() {
		System.out.println("Method from A inteface");
		
	}

}
