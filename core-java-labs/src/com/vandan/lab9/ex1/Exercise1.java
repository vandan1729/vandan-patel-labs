package com.vandan.lab9.ex1;

public class Exercise1 {
    public static void main(String[] args) {
        java.util.function.BiFunction<Integer, Integer, Integer> pow = (x, y) -> {
            int r = 1;
            for (int i = 0; i < y; i++)
                r *= x;
            return r;
        };

        System.out.println("2^8 = " + pow.apply(2, 8));
    }
}
