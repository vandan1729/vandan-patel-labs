package com.vandan.lab9.ex5;

public class Exercise5 {
    public static void main(String[] args) {
        java.util.function.IntUnaryOperator factorial = Exercise5::fact;
        System.out.println("5! = " + factorial.applyAsInt(5));
    }

    private static int fact(int n) {
        int r = 1;
        for (int i = 2; i <= n; i++)
            r *= i;
        return r;
    }
}
