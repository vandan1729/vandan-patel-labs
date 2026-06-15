package com.vandan.lab1.ex8;

public class Exercise8 {

	static boolean checkNumber(int num) {
		return ((num & (num-1)) == 0);
	}

	public static void main(String[] arg) {

		System.out.println(Exercise8.checkNumber(123));		// false
		System.out.println(Exercise8.checkNumber(128));		// true
		
	}

}
