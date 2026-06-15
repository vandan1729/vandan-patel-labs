package com.vandan.lab3.ex7;

public class Exercise7 {
    // Check positive string where chars ascend left to right
    public static boolean isPositive(String s) {
        if (s == null || s.length() < 2)
            return true;
        s = s.toUpperCase();
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) <= s.charAt(i - 1))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPositive("ANT"));
        System.out.println(isPositive("CAT"));
    }
}
