package com.sys;

import java.util.ArrayList;
import com.sys.record.Employee;
public class Company {
	
	private String vatNumber;
	//Relazione AS-A ->>> dichiarare all'interno di una classe una variabile di istanza del tipo di un altra classe. 
	private ArrayList<Employee> employees;
	private LegalAddress legalAddress;
	public String getVatNumber() {
		return vatNumber;
	}
	public void setVatNumber(String vatNumber) {
		this.vatNumber = vatNumber;
	}
	public LegalAddress getLegalAddress() {
		return legalAddress;
	}
	public void setLegalAddress(LegalAddress legalAddress) {
		this.legalAddress = legalAddress;
	}
	public ArrayList<Employee> getEmployees() {
		return employees;
	}
	public void setEmployees(ArrayList<Employee> employees) {
		this.employees = employees;
	}
	public Company(String vatNumber, LegalAddress legalAddress, ArrayList<Employee> employees) {
		super();
		this.vatNumber = vatNumber;
		this.legalAddress = legalAddress;
		this.employees = employees;
	}
	@Override
	public String toString() {
		return "Company [vatNumber=" + vatNumber + ", legalAddress=" + legalAddress + ", employees=" + employees + "]";
	}
	
	
	
}
