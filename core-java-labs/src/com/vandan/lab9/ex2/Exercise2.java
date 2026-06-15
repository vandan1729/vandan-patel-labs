package com.vandan.lab9.ex2;

public class Exercise2 {
    public static void main(String[] args) {
        java.util.function.Function<String, String> formatter = s -> String.join(" ", s.split(""));
        System.out.println(formatter.apply("CG"));
    }
}
