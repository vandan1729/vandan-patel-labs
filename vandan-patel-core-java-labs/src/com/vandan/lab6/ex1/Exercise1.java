package com.vandan.lab6.ex1;

import java.util.*;

public class Exercise1 {
	
	static List<Integer> getValues(HashMap<String, Integer> map) {
		List<Integer> valuesList = new ArrayList<>(map.values());
		Collections.sort(valuesList);
		return valuesList;
	}

	public static void main(String[] args) {

		HashMap<String, Integer> map = new HashMap<>();
		map.put("A", 20);
		map.put("D", 10);
		System.out.println(Exercise1.getValues(map));		// 10, 20

		HashMap<String, Integer> map1 = new HashMap<>();
		map1.put("ab", 8);
		map1.put("pq", 3);
		map1.put("m", 10);
		System.out.println(Exercise1.getValues(map1));		// 3, 8, 10
 
	}

}
