package com.vandan.lab3.ex1;

import java.util.*;

public class Exercise1 {

	static String modifyString(String str) {
		StringTokenizer st = new StringTokenizer(str);

		int sum = 0;
		while(st.hasMoreTokens()) {
			String num = st.nextToken();
			sum += Integer.parseInt(num);
		}
		return str.concat(" " + sum);
	}

	public static void main(String[] args) {

		System.out.println(Exercise1.modifyString("2 3 7 4"));		// 2 3 7 4 16
		System.out.println(Exercise1.modifyString("8 5 16"));		// 8 5 16 29

	}

}
