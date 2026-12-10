package com.sys.main;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Main {

	public static void main(String[] args) {
		
		
		
		Stream<String> days = Stream.of("lunedi","martedi","mercoledi","giovedi","venerdi","sabato","domenica");
		Stream<String> colors = Stream.of("bianco","nero","verde","marrone","viola","blu","rosso","rosso");
		colors.distinct().forEach(color -> System.out.println(color));
		days.forEach(x -> System.out.println("days " + x));
		
		
		Stream<String> chars = Stream.of("A","S","B","X","C");
		chars.forEachOrdered(x -> System.out.println(x));
		Stream<Integer> numbers = Stream.of(1,8,2,4,3,4,5,6,4,4);
		numbers.filter(el -> el.equals(1)).forEach(x -> System.out.println(x));
		// utilizzo
		//numbers.filter(el -> !el.equals(1)).forEach(x -> System.out.println(x));
		Stream<Integer> numbers2 = Stream.of(2,4);
		numbers2.map(z -> z * 2).forEach(x->System.out.println(x));
		
		
		Stream<Integer> numbers3 = Stream.of(3,7,4,5,6,4,3,5,4);
		
		List<Integer> numbersList = numbers3.toList();
		numbersList.forEach(a-> System.out.println(a));
		
		

	}
	
	
	

}
