package com.vandan.lab3.ex6;

public class Exercise6 {
    // Simple placeholder: reverse string and print
    public static String mirror(String s) {
        return s + "|" + new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(mirror("EARTH"));
    }
}
