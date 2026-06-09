package com.vandan.lab3.ex9;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Exercise9 {

	static int[] getTimeInterval(String date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate givenDate = LocalDate.parse(date, formatter), currentDate = LocalDate.now();

		LocalDate startDate = (givenDate.isBefore(currentDate)) ? givenDate : currentDate;
		LocalDate endDate = (givenDate.isBefore(currentDate)) ? currentDate : givenDate;
		Period period = Period.between(startDate, endDate);

		return new int[] {period.getDays(), period.getMonths(), period.getYears()};
	}

	public static void main(String[] args) {

		for(int num: Exercise9.getTimeInterval("15-11-2023"))	// 24 6 2
			System.out.println(num);
		for(int num: Exercise9.getTimeInterval("23-08-2020"))	// 16 9 5
			System.out.println(num);

	}

}
