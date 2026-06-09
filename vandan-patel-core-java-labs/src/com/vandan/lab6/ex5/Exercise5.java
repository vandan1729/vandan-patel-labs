package com.vandan.lab6.ex5;

import java.util.ArrayList;
import java.util.Collections;

public class Exercise5 {

    /**
     * Returns the second smallest element in the array using Collection APIs.
     * @param arr input integer array
     * @return second smallest element
     */
    static int getSecondSmallest(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int num : arr) {
            list.add(num);
        }

        Collections.sort(list);       // sort ascending
        list = new ArrayList<>(new java.util.LinkedHashSet<>(list)); // remove duplicates, preserve order

        if (list.size() < 2) {
            throw new IllegalArgumentException("Array must have at least 2 distinct elements.");
        }

        return list.get(1);
    }

    public static void main(String[] args) {
        System.out.println(getSecondSmallest(new int[]{5, 3, 8, 1, 9}));       // 3
        System.out.println(getSecondSmallest(new int[]{4, 4, 2, 2, 7, 1}));    // 2
        System.out.println(getSecondSmallest(new int[]{10, 20}));               // 20
        System.out.println(getSecondSmallest(new int[]{-3, -1, -7, -5}));      // -5
    }
}