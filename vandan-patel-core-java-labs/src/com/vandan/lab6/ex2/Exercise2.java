package com.vandan.lab6.ex2;

import java.util.*;

public class Exercise2 {

	static Map<Character, Integer> countChars(char[] arr) {
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		for(char ch: arr)
			map.merge(ch, 1, Integer::sum);
		return map;
	}

	public static void main(String[] args) {

		Exercise2.countChars(new char[] {'a', 'b', 'a', 'c', 'c'}).forEach((key, value) -> System.out.println("key: " + key + ", value: " + value));
		/*	a 2
		 * 	b 1
		 * 	c 2
		 */
	}

}
