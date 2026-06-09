package com.vandan.lab1.ex4;

import java.util.*;

public class Exercise4 {

	static List<Integer> getLesserPrimes(int n) {
		boolean[] arr = new boolean[n];
		List<Integer> lesserPrimes = new ArrayList<Integer>();

		for(int i = 2; i<n; i++) {
			if(arr[i])
				continue;
			for(int j = i; i*j<n; j++)
				arr[i*j] = true;
		}

		for(int i=2; i<n; i++)
			if(!arr[i])
				lesserPrimes.add(i);
		return lesserPrimes;

	}

	public static void main(String[] arg) {

		for(int num: Exercise4.getLesserPrimes(6))
			System.out.println(num);		// 2, 3, 5
		for(int num: Exercise4.getLesserPrimes(10))
			System.out.println(num);		// 2, 3, 5, 7
		for(int num: Exercise4.getLesserPrimes(15))
			System.out.println(num);		// 2, 3, 5, 7, 11, 13

	}

}