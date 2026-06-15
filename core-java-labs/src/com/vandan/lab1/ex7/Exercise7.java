package com.vandan.lab1.ex7;

public class Exercise7 {

	static boolean checkNumber(int num) {
		int prev_digit = 10;
		for(; num>0; num = num/10) {
			int digit = num%10;
			if(digit > prev_digit)
				break;
			prev_digit = digit;
		}

		return !(num>0);
	}

	public static void main(String[] arg) {

		System.out.println(Exercise7.checkNumber(123));		// true
		System.out.println(Exercise7.checkNumber(321));		// false

	}

}
