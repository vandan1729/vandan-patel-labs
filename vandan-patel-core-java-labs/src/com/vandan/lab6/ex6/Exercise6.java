package com.vandan.lab6.ex6;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Exercise6 {

    /**
     * Returns list of IDs of people eligible to vote (age > 18).
     * @param peopleMap key = person ID, value = date of birth (LocalDate)
     * @return List of eligible voter IDs
     */
    static List<String> votersList(Map<String, LocalDate> peopleMap) {
        List<String> voters = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (Map.Entry<String, LocalDate> entry : peopleMap.entrySet()) {
            String id    = entry.getKey();
            LocalDate dob = entry.getValue();
            int age = Period.between(dob, today).getYears();

            if (age > 18) {
                voters.add(id);
            }
        }

        return voters;
    }

    public static void main(String[] args) {
        Map<String, LocalDate> people = new java.util.HashMap<>();
        people.put("ID001", LocalDate.of(2000, 5, 10));   // ~25 yrs → eligible
        people.put("ID002", LocalDate.of(2010, 3, 15));   // ~15 yrs → not eligible
        people.put("ID003", LocalDate.of(1995, 8, 20));   // ~30 yrs → eligible
        people.put("ID004", LocalDate.of(2007, 11, 1));   // ~18 yrs → not eligible (exactly 18)
        people.put("ID005", LocalDate.of(2006, 1, 1));    // ~19 yrs → eligible

        List<String> result = votersList(people);

        System.out.println("Eligible Voters:");
        System.out.println("----------------");
        result.forEach(System.out::println);
    }
}