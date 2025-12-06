package com.abstraction;

public class Bmwimpl extends Bmw{

	@Override
	public void speed() {
		
		System.out.println("Bmw max speed is 320km/hr");
	}

	@Override
	public void engine() {
	   System.out.println("Bmw car has 6 stroke engine ");
		
	}

	@Override
	public void gear() {
		System.out.println("Bmw car has 6 gears");
		
	}

}
