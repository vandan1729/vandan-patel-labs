package com.vandan.lab3.ex2;

public class Exercise2 {

	static String getImage(String str) {
		StringBuffer sbf = new StringBuffer(str);
		sbf.reverse();
		return str.concat("|" + sbf.toString());
	}

	public static void main(String[] args) {

		System.out.println(Exercise2.getImage("EARTH"));		// EARTH|HTRAE
		System.out.println(Exercise2.getImage("JAVA"));		// JAVA|AVAJ

	}

}
