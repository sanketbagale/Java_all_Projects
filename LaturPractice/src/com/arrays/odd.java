package com.arrays;

public class odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stubi
		int [] ar= {10,11,12,13};
		int even=0;
		int odd = 0;
		for(int i = 0;i<ar.length;i++) {
			if(ar[i]%2==0) {
				even++;
			}
			else {
				odd++;
			}
		}
		System.out.println("even number is "+even);
		System.out.println("odd number is"+odd);

	}

}
