package com.vandan.lab2.ex1;

import java.util.*;

public class Exercise1 {
	
	static int getSecondSmallest(int[] arr) {
		Arrays.sort(arr);
		return arr[1];
	}

	public static void main(String[] arg) {

		System.out.println(Exercise1.getSecondSmallest(new int[] {1, 2}));			// 2
		System.out.println(Exercise1.getSecondSmallest(new int[] {2, 3, 1}));		// 2
		System.out.println(Exercise1.getSecondSmallest(new int[] {7, 3, 5, 1}));	// 3

	}

}
