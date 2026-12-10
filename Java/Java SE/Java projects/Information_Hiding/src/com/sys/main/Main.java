package com.sys.main;

import com.sys.Person;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p1 = new Person();
		p1.setFirstName("Flavio");
		p1.setLastName("Pesci");
		p1.setAge(20);
		
		System.out.println(" Nome: " + p1.getFirstName() + " / " + "Cognome: " + p1.getLastName() + " / " + "Età: " + p1.getAge() );
	}

}
