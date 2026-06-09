package com.vandan.lab2.ex4;

import java.util.*;

public class Exercise4 {
	
	static int[] modifyArray(int[] arr) {
		Set<Integer> set = new HashSet<Integer>();
		for(int num: arr)
			set.add(num);

		arr = new int[set.size()];
		int index = 0;
		for(Integer num: set)
			arr[index++] = (num != null)? num : 0;

		Arrays.sort(arr);
		return arr;
	}

	public static void main(String[] arg) {

		for(int num: Exercise4.modifyArray(new int[] {3, 1, 2, 1, 2}))		// 1, 2, 3
			System.out.println(num);
		for(int num: Exercise4.modifyArray(new int[] {3, 1, 5, 3, 1}))		// 1, 3, 5
			System.out.println(num);

	}

}
