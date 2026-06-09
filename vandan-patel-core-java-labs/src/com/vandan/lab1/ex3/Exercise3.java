package com.vandan.lab1.ex3;

public class Exercise3 {

	static int recursiveFibonacci(int n) {
		if (n == 0 || n ==1)
			return 1;
		else
			return recursiveFibonacci(n-1) + recursiveFibonacci(n-2);
	}

	static int iterativeFibonacci(int n) {
		if (n == 0 || n == 1)
			return 1;

		int[] arr = {1, 1};
		for(int i = 0; i<n; i++)
			arr[i%2] = arr[i%2] + arr[(i+1)%2];

		return arr[n%2];
	}

	public static void main(String[] arg) {
		
		System.out.println(iterativeFibonacci(1));	// 1
		System.out.println(iterativeFibonacci(4));	// 5
		System.out.println(iterativeFibonacci(10));	// 89

		System.out.println(recursiveFibonacci(1));	// 1
		System.out.println(recursiveFibonacci(4));	// 5
		System.out.println(recursiveFibonacci(10));	// 89

	}

}
