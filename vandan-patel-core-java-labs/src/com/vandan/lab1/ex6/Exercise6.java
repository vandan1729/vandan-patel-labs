package com.vandan.lab1.ex6;

public class Exercise6 {

	static int calculateDifference(int n) {
		int sumOfSquares = n*(n+1)*(2*n+1)/6;
		int squareOfSum = (int) Math.pow(n*(n+1)/2, 2);
		return sumOfSquares - squareOfSum;
	}

	public static void main(String[] arg) {

		System.out.println(Exercise6.calculateDifference(2));		// -4
		System.out.println(Exercise6.calculateDifference(5));		// -170
		System.out.println(Exercise6.calculateDifference(10));		// -2640

	}

}
