package com.sys.main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import com.sys.Course;
import com.sys.Student;

public class Main {

	public static void main(String[] args) {
		
		
		//Array
		
		int arrayInt [] = new int [3];
		
		arrayInt [0] = 2;
		arrayInt [1] = 10;
		arrayInt [2] = 40;
		
		for (int i = 0 ; i < arrayInt.length ; i++)  {
			System.out.println(arrayInt[i]);
		}
		
		
		// migliore al livello di performance
		//int arrayInt [] = {3,5,5};
		
		Course coursesArr [] = new Course[2];
		
		coursesArr [0] = new Course("234","Java SE", "via mosca 45");
		coursesArr [1] = new Course("234","Java SE", "via mosca 45");
		
		for (Course course : coursesArr) {
			System.out.println(course.toString());
		}
		
		Object array [] = new Object[2];
		
		array[0] = new Course("103", "Angular" , "Via cikolino");
		array[1] = new Student("103", 2);
		
		//For enanched
		for (Object object : array) {
			System.out.println(object);
		}
		
		
		//ArrayList
		
		
		ArrayList<Course> courses = new ArrayList<>();
		//La JVM assegna in automatico un riferimento all'oggetto, capendo in automatico che si tratta di un costruttore)
		courses.add(new Course("asd", "asd", "sad"));
		System.out.println(courses);
		
		
		//Metodo utilizzabile per ArrayList e List
		courses.forEach((course)-> System.out.println("coursesList" + course.toString()));
		
		//Autoboxing Jvm converte in automatico in Integer
		ArrayList <Integer> numbersList = new ArrayList<>();
		numbersList.add(2);
		numbersList.add(9);
		numbersList.add(10);
		numbersList.forEach((number)->System.out.println("asd" + number.toString()));
		
		
		ArrayList<String> daysList = new ArrayList<>();
		
		daysList.add("Lunedi");
		daysList.add("Martedi");
		daysList.add("Mercoledi");
		daysList.add("Giovedi");
		daysList.add("Venerdi");
		daysList.add("Sabato");
		daysList.add("Domenica");
		daysList.add("Lunedi");
		
		daysList.forEach((x) -> System.out.println("daysList " + x));
		
		
		//HashSet
		
		
		HashSet<String> daysSet = new HashSet<>();
		
		daysSet.add("Lunedi");
		daysSet.add("Martedi");
		daysSet.add("Mercoledi");
		daysSet.add("Giovedi");
		daysSet.add("Venerdi");
		daysSet.add("Sabato");
		daysSet.add("Domenica");
		daysSet.add("Lunedi");
		
		
		daysSet.forEach(day -> System.out.println(day));
		
		//For enanched
		for (String day : daysSet) {
			System.out.println(day);
		}
		
		Course c2 = new Course("34543", "Javascript","Rome");
		Course c3 = new Course("34543", "Javascript","Rome");
		HashSet<Course> courseSet = new HashSet<>();
		courseSet.add(c2);
		courseSet.add(c3);
		courseSet.forEach(c -> System.out.println(c));
		
		
		HashMap<String,Course> coursesMap = new HashMap<>();
		
		coursesMap.put("k1", c2);
		coursesMap.put("k2", c3);
		
		coursesMap.forEach((k,v)-> System.out.println(k + v));
		
		
		/* 
		 * 
		 * Final :
		 * 
		   final è una parola chiave di Java che si può associare ad una variavile, un metodo o una classe.
		   final può essere utlizzato per creare delle costanti nelle variabili.
		   non posso usare la parola abstract e final insieme in un metodo.
		   su una classe final impedisce l'eridarietà.
		   
		   
		   Static : 
		*/
		
		
		
	}
	
}
