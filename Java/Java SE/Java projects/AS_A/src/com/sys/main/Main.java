package com.sys.main;

import java.util.ArrayList;

import com.sys.Company;
import com.sys.record.*;
import com.sys.LegalAddress;
import com.sys.enumeration.Level;

public class Main {

	public static void main(String[] args) {
		
		LegalAddress legalAddress = new LegalAddress("Via Mosca", "45","Roma", "00234");
		ArrayList<Employee> arrayEmployee = new ArrayList<>();
		
		Employee emp2 = new Employee("234","name2",2);
		
		arrayEmployee.add(new Employee("4544234" ,"Francesco", Level.low.getValue()));
		arrayEmployee.add(new Employee("45777564565" ,"Cikolino", Level.high.getValue()));
		
		
		// Se nella lista dei parametri ci stanno delle reference esse vivranno nell'heap invece del classico stack.
		Company c1 = new Company("IT123455345245654435", legalAddress, arrayEmployee);
		System.out.println(c1.toString());
		
		
		
		
	}
}
