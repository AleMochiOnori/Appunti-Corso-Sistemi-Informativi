package com.sys.main;

import com.sys.Person;

public class Main {
	
	//Invocato dal compilatore
	public static void main(String[] args) {
		
		//variabile locale
		//Nascita oggetto
		Person p1 = new Person("Alessandro","Mochi Onori", 27);
		System.out.println(p1.toString());
		Person p2 = new Person("Mario","Rossi", 20);
		System.out.println(p2.toString());
		
		
		//Il garbage collector distrugge l'oggetto poichè è Null.
		//La best pratcise è deferenziare l'oggetto una volta che ha compiuto il suo scopo assegnando null.
		p1 = null;
		
		
		//violare il funzionamento impostato per il garbage collector
		//BAD PRATCTICE
		System.gc();
		
	}

}
