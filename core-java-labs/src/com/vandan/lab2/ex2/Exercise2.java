package com.vandan.lab2.ex2;

public class Exercise2 {

	static String[] sortStrings(String[] arr) {
		int size = arr.length, i = 0;
		for(; i<(size+1)/2; i++)
			arr[i] = arr[i].toUpperCase();
		for(; i<size; i++)
			arr[i] = arr[i].toLowerCase();
		return arr;
	}

	public static void main(String[] arg) {

		for(String str: Exercise2.sortStrings(new String[] {"aB", "Cd"}))		// AB cd
			System.out.println(str);
		for(String str: Exercise2.sortStrings(new String[] {"Xy", "Z", "t"}))	// XY Z t
			System.out.println(str);

	}

}
