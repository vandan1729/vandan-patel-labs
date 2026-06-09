package com.vandan.lab6.ex4;

import java.util.*;

public class Exercise4 {

    /**
     * Accepts student marks and returns medal-eligible students with their medal type.
     * @param marksMap key = registration number, value = marks
     * @return HashMap of eligible students with medal type
     */
    static HashMap<String, String> getStudents(HashMap<String, Integer> marksMap) {
        HashMap<String, String> medalMap = new HashMap<>();

        for (Map.Entry<String, Integer> entry : marksMap.entrySet()) {
            String regNo = entry.getKey();
            int marks    = entry.getValue();

            if (marks >= 90) {
                medalMap.put(regNo, "Gold");
            } else if (marks >= 80) {
                medalMap.put(regNo, "Silver");
            } else if (marks >= 70) {
                medalMap.put(regNo, "Bronze");
            }
            // below 70 → not eligible, not added
        }

        return medalMap;
    }

    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        students.put("REG001", 95);
        students.put("REG002", 85);
        students.put("REG003", 73);
        students.put("REG004", 60);
        students.put("REG005", 90);
        students.put("REG006", 78);

        HashMap<String, String> result = getStudents(students);

        System.out.println("Medal Eligible Students:");
        System.out.println("------------------------");
        result.forEach((reg, medal) ->
            System.out.printf("%-10s -> %s%n", reg, medal));
    }
}