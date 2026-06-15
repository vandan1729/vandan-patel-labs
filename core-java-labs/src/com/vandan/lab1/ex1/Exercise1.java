package com.vandan.lab1.ex1;

public class Exercise1 {

	static int getSumOfCubes(int num) {
		int sumOfCubes = 0;
		while(num > 0) {
			int digit = num%10;
			sumOfCubes += Math.pow(digit, 3);
			num = num/10;
		}

		return sumOfCubes;
	}

	public static void main(String[] args) {

		System.out.println(Exercise1.getSumOfCubes(12));	// 9
		System.out.println(Exercise1.getSumOfCubes(123));	// 36

	}

}
