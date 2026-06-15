package com.vandan.lab6.ex3;

import java.util.*;

public class Exercise3 {
	
	static Map<Integer, Integer> getSquares(int[] arr) {
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		for(int num: arr)
			map.put(num, num*num);
		return map;
	}
	
	public static void main(String[] args) {
		
		Exercise3.getSquares(new int[] {1, 3, 6, 2}).forEach((key, value) -> System.out.println("key: " + key + ", value: " + value));
		/*	1 1
		 * 	2 4
		 * 	3 9
		 * 	6 36
		 */
	}

}
