package com.vandan.lab2.ex3;

import java.util.*;

public class Exercise3 {

	static int[] getSorted(int[] arr) {
		for(int i=0; i<arr.length; i++) {
			int num = arr[i], reverse_num = 0;
			while(num>0) {
				reverse_num = reverse_num*10 + num%10;
				num = num/10;
			}
			arr[i] = reverse_num;
		}

		Arrays.sort(arr);
		return arr;
	}

	public static void main(String[] arg) {

		for(int num: Exercise3.getSorted(new int[] {123, 4875}))	// 321 5784
			System.out.println(num);
		for(int num: Exercise3.getSorted(new int[] {592, 7028}))	// 295 8207
			System.out.println(num);

	}

}
