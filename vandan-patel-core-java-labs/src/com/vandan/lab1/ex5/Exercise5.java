package com.vandan.lab1.ex5;

public class Exercise5 {

	static int calculateSum(int n) {
		int sum = 0;
		int multiple3 = 3, multiple5 = 5;

		while(n > 0) {
			if(multiple3 < multiple5) {
				sum += multiple3;
				multiple3 += 3;
				n--;
			} else if (multiple3 > multiple5) {
				sum += multiple5;
				multiple5 += 5;
				n--;
			} else {
				multiple3 += 3;
				multiple5 += 5;
				sum += multiple3;
				n--;
			}
		}

		return sum;
	}

	public static void main(String[] arg) {

		System.out.println(Exercise5.calculateSum(5));		// 33
		System.out.println(Exercise5.calculateSum(10));		// 122
		System.out.println(Exercise5.calculateSum(15));		// 264

	}

}
