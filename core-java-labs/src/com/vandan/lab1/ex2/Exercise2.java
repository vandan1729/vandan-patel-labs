package com.vandan.lab1.ex2;

public class Exercise2 {

	static String getAction(String lightColor) {
		return switch (lightColor) {
		case "red" -> "stop";
		case "yellow" -> "ready";
		case "green"-> "go";
		default -> "Invalid Input";
		};
	}

	public static void main(String[] arg) {

		System.out.println(Exercise2.getAction("red"));		// stop
		System.out.println(Exercise2.getAction("green"));	// go
		System.out.println(Exercise2.getAction("yellow"));	// ready
		System.out.println(Exercise2.getAction("blue"));	// Invalid Input

	}

}
