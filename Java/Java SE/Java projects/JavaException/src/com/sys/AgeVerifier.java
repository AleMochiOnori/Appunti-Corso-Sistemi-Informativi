package com.sys;

public class AgeVerifier {
	
	
	public void veryfyAge(int age) throws BadAgeException {
		if(age >= 18) {
			System.out.println("maggiorenne");
		} 
		//Un metodo che ne invoca un altro che lancia un eccezione deve a  sua volta deve lanciare la sua stessa eccezione.
		else throw new BadAgeException("Età non consona");
	}
	
}
