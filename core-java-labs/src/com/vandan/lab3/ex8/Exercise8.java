package com.vandan.lab3.ex8;

public class Exercise8 {

	static boolean checkString(String str) {
		for(int i=1; i<str.length(); i++) {
			if(str.charAt(i) < str.charAt(i-1))
				return false;
		}
		return true;
	}

	public static void main(String[] arg) {

		System.out.println(Exercise8.checkString("ANT"));		// true
		System.out.println(Exercise8.checkString("XAD"));		// false

	}

}
