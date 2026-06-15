package com.vandan.lab6.ex7;

import java.util.ArrayList;
import java.util.Collections;

public class Exercise7 {

    /**
     * Reverses the digits of each number in the array and returns sorted result.
     * @param arr input integer array
     * @return sorted array of digit-reversed numbers
     */
    static int[] getSorted(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int num : arr) {
            String reversed = new StringBuilder(String.valueOf(Math.abs(num)))
                                    .reverse()
                                    .toString();
            list.add(Integer.parseInt(reversed));
        }

        Collections.sort(list);

        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] input1 = { 12, 53, 91, 44, 7 };
        int[] input2 = { 100, 200, 305, 450 };
        int[] input3 = { 5, 23, 100, 89 };

        System.out.println("Test 1: " + java.util.Arrays.toString(getSorted(input1)));
        System.out.println("Test 2: " + java.util.Arrays.toString(getSorted(input2)));
        System.out.println("Test 3: " + java.util.Arrays.toString(getSorted(input3)));
    }
}