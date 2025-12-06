package com.javainterface;

public class ABclassimpl implements Aclass,Bclass {

	@Override
	public void displayB() {
		System.out.println("Calling from B class into ABclass");
		
	}

	@Override
	public void displayA() {
		System.out.println("Calling from A class into ABclass");
		
	}

}
