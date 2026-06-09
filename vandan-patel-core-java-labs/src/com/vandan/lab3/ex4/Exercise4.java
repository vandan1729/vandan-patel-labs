package com.vandan.lab3.ex4;

public class Exercise4 {

	static int modifyNumber(int number1) {
		String str = Integer.toString(number1);
		char[] arr = new char[str.length()];
		int i = 1;
		for(; i<str.length(); i++)
			arr[i-1] = (char) (Math.abs(str.charAt(i-1) - str.charAt(i)) + '0');

		arr[i-1] = str.charAt(i-1);
		return Integer.parseInt(new String(arr));
	}

	public static void main(String[] args) {

		System.out.println(Exercise4.modifyNumber(136));	// 236
		System.out.println(Exercise4.modifyNumber(814));	// 734

	}

}
