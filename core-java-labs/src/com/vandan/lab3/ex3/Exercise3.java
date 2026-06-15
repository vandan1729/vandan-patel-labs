package com.vandan.lab3.ex3;

import java.util.*;

public class Exercise3 {

	static String alterString(String str) {
		char[] arr = str.toCharArray();
		Map<Character, Boolean> vowels = new HashMap<>();
		vowels.put('a', true);
		vowels.put('e', true);
		vowels.put('i', true);
		vowels.put('o', true);
		vowels.put('u', true);

		for(int i=0; i<arr.length; i++) {
			if(!vowels.containsKey(arr[i])) {
				arr[i] = (char) ((int) arr[i]+1);
			}
		}

		return new String(arr);
	}

	public static void main(String[] args) {

		System.out.println(Exercise3.alterString("abcde"));	// acdee
		System.out.println(Exercise3.alterString("pqrs"));		// qrst

	}

}
